package com.itsMicah.app.services;

import com.amazonaws.services.s3.AmazonS3;
import com.amazonaws.services.s3.model.CannedAccessControlList;
import com.amazonaws.services.s3.model.DeleteObjectRequest;
import com.amazonaws.services.s3.model.ObjectMetadata;
import com.amazonaws.services.s3.model.PutObjectRequest;
import lombok.SneakyThrows;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

@Service
public class DigitalOceanService {

    final static private String bucketName = System.getenv("STORAGE_BUCKET");

    @Autowired
    AmazonS3 s3Client;

    @SneakyThrows
    public void createFile(com.itsMicah.app.domain.File file, MultipartFile fileData) {
        String key = "image/" + file.getFileName();
        ObjectMetadata metadata = new ObjectMetadata();

        metadata.setContentLength(fileData.getInputStream().available());
        if (fileData.getContentType() != null && !"".equals(fileData.getContentType())) {
            metadata.setContentType(fileData.getContentType());
        }

        s3Client.putObject(new PutObjectRequest(bucketName, key, fileData.getInputStream(), metadata)
                .withCannedAcl(CannedAccessControlList.PublicRead));
    }

    @SneakyThrows
    public void createFile(com.itsMicah.app.domain.File file, MultipartFile fileData, String bucketName) {
        String key = bucketName + "/image/" + file.getFileName();
        ObjectMetadata metadata = new ObjectMetadata();

        metadata.setContentLength(fileData.getInputStream().available());
        if (fileData.getContentType() != null && !"".equals(fileData.getContentType())) {
            metadata.setContentType(fileData.getContentType());
        }

        s3Client.putObject(new PutObjectRequest(bucketName, key, fileData.getInputStream(), metadata)
                .withCannedAcl(CannedAccessControlList.PublicRead));
    }

    public void deleteFile(com.itsMicah.app.domain.File file) {
        String key = "image/" + file.getFileName();
        s3Client.deleteObject(new DeleteObjectRequest(bucketName, key));
    }
}
