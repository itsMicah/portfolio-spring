package com.itsMicah.app.controllers;

import com.itsMicah.app.services.FileService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/file")
public class FileController {

    Logger logger = LoggerFactory.getLogger(FileController.class);

    public FileService fileService;

    public FileController() { }

    @Autowired
    public FileController(FileService fileService) {
        this.fileService = fileService;
    }

}
