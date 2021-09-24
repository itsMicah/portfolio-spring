package com.itsMicah.app.services;

import com.itsMicah.app.domain.Event;
import com.itsMicah.app.domain.File;
import com.itsMicah.app.exceptions.EventNotFoundException;
import com.itsMicah.app.repositories.EventRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.util.Optional;
import java.util.Set;
import java.util.UUID;

@Service
public class EventService {

    private static final String bucketName = "micerbeats-live-events";

    EventRepository eventRepository;
    FileService fileService;
    GoogleStorageService googleStorageService;

    Logger logger = LoggerFactory.getLogger(EventService.class);

    EventService() {}

    @Autowired
    EventService(EventRepository eventRepository, FileService fileService, GoogleStorageService googleStorageService) {
        this.eventRepository = eventRepository;
        this.fileService = fileService;
        this.googleStorageService = googleStorageService;
    }

    public Event saveEvent(Event event) {
        UUID uuid = UUID.randomUUID();
        event.setUuid(uuid.toString());
        logger.info(this.eventRepository.toString());
        Event newEvent = this.eventRepository.save(event);
        logger.debug("New event created: " + newEvent.getId());
        return newEvent;
    }

    public Event getEvent(Long id) {
        Optional <Event> event = this.eventRepository.findById(id);

        if (!event.isPresent()) {
            throw new EventNotFoundException(id);
        }

        return event.get();
    }

    public void deleteEvent(Long id) {
        this.eventRepository.deleteById(id);
        logger.debug("Event deleted: " + id);
    }

    public Page<Event> listAllByPage(Pageable page) {
        return eventRepository.findAll(page);
    }

    public String getEventUuid(String code) {
        Optional <Event> result = this.eventRepository.getEventByCode(code);
        if (!result.isPresent()) {
            throw new EventNotFoundException(0L);
        }

        Event event = result.get();
        return event.getUuid();
    }

    public Event getLive(String code, String uuid) {
        Optional <Event> result = this.eventRepository.getEventByCodeAndUuid(code, uuid);
        if (!result.isPresent()) {
            throw new EventNotFoundException(0L);
        }

        return result.get();
    }

    public Long addFileToEvent(MultipartFile fileData, String title, Event event) {
        fileService.validateFileType(fileData);
        File file = fileService.generateNewFile(fileData, title);
        file.setDescription("event file upload");
        file = fileService.saveFile(file);

        googleStorageService.createFile(file, fileData, bucketName);

        Set<File> files = event.getFiles();
        files.add(file);
        event.setFiles(files);

        saveEvent(event);

        return file.getId();
    }


}
