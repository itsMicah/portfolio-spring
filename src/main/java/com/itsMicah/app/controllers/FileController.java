package com.itsMicah.app.controllers;

import com.google.cloud.storage.Blob;
import com.itsMicah.app.domain.File;
import com.itsMicah.app.dto.EditFile;
import com.itsMicah.app.exceptions.FileNotFoundException;
import com.itsMicah.app.services.FileService;
import com.itsMicah.app.services.GoogleStorageService;
import com.itsMicah.app.services.TagService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.util.UriComponentsBuilder;

import javax.servlet.http.HttpServletResponse;
import javax.validation.Valid;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/file")
public class FileController {

    Logger logger = LoggerFactory.getLogger(FileController.class);
    public FileService fileService;
    public TagService tagService;
    public GoogleStorageService googleStorageService;

    public FileController() { }

    @Autowired
    public FileController(FileService fileService, TagService tagService, GoogleStorageService googleStorageService) {
        this.fileService = fileService;
        this.tagService = tagService;
        this.googleStorageService = googleStorageService;
    }

    @PostMapping()
    public Long createFile(
            @RequestParam("fileData") MultipartFile fileData,
            @RequestParam(value = "title", required = false) String title,
            @RequestParam(value = "description", required = false, defaultValue = "") String description
    ) {
        fileService.validateFileType(fileData);
        File file = fileService.generateNewFile(fileData, description, title);
        this.googleStorageService.createFile(file, fileData);
        file = fileService.saveFile(file);
        return file.getId();
    }

    @RequestMapping(value = "/{id}", method = RequestMethod.GET, produces = {"application/json"})
    @ResponseStatus(HttpStatus.OK)
    @ResponseBody
    public File getFile(@PathVariable Long id) {
        Optional<File> file = fileService.getFile(id);
        if (! file.isPresent()) {
            throw new FileNotFoundException(id);
        }

        return file.get();
    }

    @PutMapping(value = "/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void editFile(@PathVariable Long id, @Valid @RequestBody EditFile file) {
        Optional<File> storedFile = fileService.getFile(id);
        if (! storedFile.isPresent()) {
            throw new FileNotFoundException(id);
        }

        File updatedFile = storedFile.get();
        updatedFile.setTitle(file.getTitle());
        updatedFile.setDescription(file.getDescription());

        fileService.saveFile(updatedFile);
    }

    @RequestMapping(value = "/{id}", method = RequestMethod.DELETE, produces = {"application/json"})
    @ResponseStatus(HttpStatus.OK)
    @ResponseBody
    public boolean deleteFile(@PathVariable Long id) {
        fileService.deleteFile(id);
        return true;
    }

    @GetMapping(params = { "page", "size" })
    public Page<File> getAllFiles(@RequestParam(name = "page", defaultValue = "0", required = false) int page,
                                  @RequestParam(name = "size", defaultValue = "10", required = false) int size, UriComponentsBuilder uriBuilder,
                                  HttpServletResponse response) {
        Pageable pageable = PageRequest.of(page, size, Sort.by(Sort.Order.asc("id")));
        return fileService.listAllByPage(pageable);
    }

}
