package com.itsMicah.app.services;

import com.itsMicah.app.domain.File;
import com.itsMicah.app.domain.Post;
import com.itsMicah.app.exceptions.FileNotFoundException;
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

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;
import java.util.Optional;

@Service
public class FileService {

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

    @SneakyThrows
    public File generateNewFile(MultipartFile fileData, String description) {
        String name = fileData.getOriginalFilename();
        String type = FilenameUtils.getExtension(name);
        String baseName = FilenameUtils.getBaseName(name);

        return new File(baseName, type, description);
    }

    public Path storeFile(MultipartFile fileData) {
        String UPLOAD_FOLDER = System.getenv("PORTFOLIO_UPLOAD_FOLDER");
        String fileName = fileData.getOriginalFilename();
        Path path = Paths.get(UPLOAD_FOLDER + fileData.getOriginalFilename());

        try {
            byte[] bytes = fileData.getBytes();
            logger.info("HEY!!!!!");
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

            Path path = Paths.get(file.get().getLocation());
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
}
