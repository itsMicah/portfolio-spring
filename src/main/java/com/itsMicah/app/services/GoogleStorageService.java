package com.itsMicah.app.services;

import com.google.cloud.storage.*;
import lombok.SneakyThrows;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.nio.file.Files;
import java.nio.file.Paths;

@Service
public class GoogleStorageService {

    final static private String bucketName = "portfolio-230220.appspot.com";

    @SneakyThrows
    public Blob createFile(com.itsMicah.app.domain.File file, MultipartFile fileData) {
        Storage storage = StorageOptions.newBuilder().setProjectId("portfolio-230220").build().getService();
        String objectName = file.getName();
        BlobId blobId = BlobId.of(bucketName, objectName);

        BlobInfo blobInfo = BlobInfo.newBuilder(blobId).setContentType("image/" + file.getType()).build();
        return storage.create(blobInfo, fileData.getBytes());
    }

    public void deleteFile(com.itsMicah.app.domain.File file) {
        Storage storage = StorageOptions.newBuilder().setProjectId("portfolio-230220").build().getService();
        storage.delete(bucketName, file.getName());
    }


}
