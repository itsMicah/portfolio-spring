package com.itsMicah.app.controllers;

import com.itsMicah.app.domain.Slideshow;
import com.itsMicah.app.exceptions.SlideshowNotFoundException;
import com.itsMicah.app.services.SlideshowService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;
import java.util.Optional;

@RestController
@RequestMapping("/slideshow")
public class SlideshowController {


    Logger logger = LoggerFactory.getLogger(SlideshowController.class);

    public SlideshowService slideshowService;

    @Autowired
    public SlideshowController() {}

    @PostMapping()
    public Long createSlideshow(@Valid @RequestBody Slideshow slideshow) {
        logger.debug("Creating slideshow", slideshow);

        slideshow = slideshowService.saveSlideshow(slideshow);
        return slideshow.getId();
    }

    @GetMapping("/{id}")
    @ResponseStatus(HttpStatus.OK)
    public Slideshow getSlideshow(@PathVariable Long id) {
        logger.debug("Get slideshow by id", id);

        return slideshowService.getSlideshow(id);
    }

    @PutMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void editSlideshow(@PathVariable Long id, @Valid @RequestBody Slideshow slideshow) {
        logger.debug("Editing slideshow", id);

        Slideshow storedSlideshow = slideshowService.getSlideshow(id);

        storedSlideshow.setName(slideshow.getName());

        slideshowService.saveSlideshow(storedSlideshow);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteSlideshow(@PathVariable Long id) {
        logger.debug("Deleting slideshow", id);

        slideshowService.deleteSlideshow(id);
    }

}
