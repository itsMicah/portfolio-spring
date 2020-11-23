package com.itsMicah.app.services;

import com.itsMicah.app.domain.File;
import com.itsMicah.app.exceptions.FileNotFoundException;
import com.itsMicah.app.exceptions.InvalidFilePathException;
import com.itsMicah.app.exceptions.InvalidFileTypeException;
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

    @Autowired
    public FileService(FileRepository fileRepository) {
        this.fileRepository = fileRepository;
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

    public Path storeFile(File file, MultipartFile fileData) {
        String fileName = fileData.getOriginalFilename();
        Path path = Paths.get(file.generateServerPath());

        try {
            byte[] bytes = fileData.getBytes();
            Files.write(path, bytes);
            return path;
        } catch(IOException e) {
            logger.error(
                String.format("Error storing file: %s", fileName), e
            );
            return null;
        }
    }

    public void deleteFile(Long id) {
        try {
            Optional<File> file = getFile(id);

            if (! file.isPresent()) {
                throw new FileNotFoundException(id);
            }

            Path path = Paths.get(file.get().generateServerPath());
            Files.delete(path);

            fileRepository.deleteById(id);
        } catch (IOException e) {
            logger.error(
                    String.format("Error deleting file by ID %s", id), e
            );
        }
    }

    public Page<File> searchAllByPage(Pageable pageable, List<String> tags) {
        return fileRepository.searchFilesByTags(pageable, tags);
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
