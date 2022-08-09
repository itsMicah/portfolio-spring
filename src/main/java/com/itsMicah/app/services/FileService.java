package com.itsMicah.app.services;

import com.google.cloud.storage.Blob;
import com.itsMicah.app.domain.File;
import com.itsMicah.app.exceptions.FileNotFoundException;
import com.itsMicah.app.exceptions.InvalidFilePathException;
import com.itsMicah.app.exceptions.InvalidFileTypeException;
import com.itsMicah.app.exceptions.UnableToDeleteFileException;
import com.itsMicah.app.repositories.FileRepository;
import lombok.SneakyThrows;
import org.apache.commons.io.FilenameUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import javax.activation.MimetypesFileTypeMap;
import javax.imageio.ImageIO;
import java.awt.*;
import java.io.IOException;
import java.nio.file.*;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;

@Service
public class FileService {

    private static final List<String> contentTypes = Arrays.asList("image/png", "image/jpeg", "image/gif");

    Logger logger = LoggerFactory.getLogger(FileService.class);

    FileRepository fileRepository;
    GoogleStorageService googleStorageService;
    DigitalOceanService digitalOceanService;

    public FileService() {

    }

    @Autowired
    public FileService(FileRepository fileRepository, DigitalOceanService digitalOceanService) {
        this.fileRepository = fileRepository;
        this.digitalOceanService = digitalOceanService;
    }

    public File saveFile(File file) {
        return fileRepository.save(file);
    }

    public Optional<File> getFile(Long id) {
        return fileRepository.findById(id);
    }

    public File generateNewFile(MultipartFile fileData, String description, String title) {
        String rawName = fileData.getOriginalFilename();
        String type = FilenameUtils.getExtension(rawName);
        String baseName = FilenameUtils.getBaseName(rawName);
        return new File(baseName, type, description, title);
    }

    public File generateNewFile(MultipartFile fileData,String title) {
        String rawName = fileData.getOriginalFilename();
        String type = FilenameUtils.getExtension(rawName);
        String baseName = FilenameUtils.getBaseName(rawName);
        return new File(baseName, type, title);
    }

    public void deleteFile(Long id) {
        Optional<File> file = getFile(id);
        if (!file.isPresent()) {
            throw new FileNotFoundException(id);
        }
        digitalOceanService.deleteFile(file.get());
        fileRepository.deleteById(id);
    }

    public Page<File> listAllByPage(Pageable pageable) {
        return fileRepository.findAll(pageable);
    }

    public void validateFileType(MultipartFile file) {
        String fileContentType = file.getContentType();
        if (! contentTypes.contains(fileContentType)) {
            throw new InvalidFileTypeException();
        }
    }
}
