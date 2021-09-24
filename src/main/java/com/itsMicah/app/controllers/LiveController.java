package com.itsMicah.app.controllers;

import com.itsMicah.app.domain.Event;
import com.itsMicah.app.domain.File;
import com.itsMicah.app.dto.LiveForm;
import com.itsMicah.app.services.EventService;
import com.itsMicah.app.services.FileService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import javax.validation.Valid;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import java.util.stream.Stream;

@RestController
@RequestMapping("/live")
class LiveController {

    Logger logger = LoggerFactory.getLogger(LiveController.class);

    EventService eventService;
    FileService fileService;

    public LiveController() { }

    public LiveController(EventService eventService, FileService fileService) {

        this.eventService = eventService;
        this.fileService = fileService;

    }

    @PostMapping("/login")
    @ResponseStatus(HttpStatus.CREATED)
    public String liveLogin(@Valid @RequestBody LiveForm event) {
        String code = event.getCode();

        return eventService.getEventUuid(code);
    }

    @PostMapping("/event")
    @ResponseStatus(HttpStatus.CREATED)
    public Event getLive(@Valid @RequestBody LiveForm event) {
        String code = event.getCode();
        String uuid = event.getUuid();

        return eventService.getLive(code, uuid);
    }

    @PostMapping("/file")
    public List<Long> uploadMedia(
            @RequestParam("fileData") MultipartFile[] files,
            @RequestParam(value = "title", required = false) String title,
            @RequestParam(value = "code", required = true) String code,
            @RequestParam(value = "token", required = true) String token
    ) {
        Event event = eventService.getLive(code, token);
        List<Long> fileIds = new ArrayList<>();

        for (MultipartFile fileData : files) {
            String name = fileData.getOriginalFilename();
            try {
                logger.info("Attempting to upload file: " + name);
                logger.info("- File size " + fileData.getSize());
                Long id = eventService.addFileToEvent(fileData, title, event);
                logger.info("File upload success: " + name);
                fileIds.add(id);
            } catch (Exception error) {
                logger.error("Error uploading file " + name);
                logger.error(error.toString());
            }
        }

        return fileIds;
    }
}
