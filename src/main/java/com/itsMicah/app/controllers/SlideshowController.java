package com.itsMicah.app.controllers;

import com.itsMicah.app.domain.Slideshow;
import com.itsMicah.app.services.SlideshowService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.util.UriComponentsBuilder;

import javax.servlet.http.HttpServletResponse;
import javax.validation.Valid;

@RestController
@RequestMapping("/slideshow")
public class SlideshowController {

    Logger logger = LoggerFactory.getLogger(SlideshowController.class);

    public SlideshowService slideshowService;

    public SlideshowController(SlideshowService slideshowService) {
        this.slideshowService = slideshowService;
    }

    @PostMapping()
    @ResponseStatus(HttpStatus.CREATED)
    public Long createSlideshow(@Valid @RequestBody Slideshow slideshow) {
        logger.debug("Creating slideshow", slideshow);

        slideshow = slideshowService.saveSlideshow(slideshow);
        return slideshow.getId();
    }

    @RequestMapping(value = "/{id}", method = RequestMethod.GET, produces = {"application/json"})
    @ResponseStatus(HttpStatus.OK)
    @ResponseBody
    public Slideshow getSlideshow(@PathVariable Long id) {
        logger.debug("Get slideshow by id", id);

        return slideshowService.getSlideshow(id);
    }

    @RequestMapping(value = "/{id}", method = RequestMethod.PUT, produces = {"application/json"})
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void editSlideshow(@PathVariable Long id, @Valid @RequestBody Slideshow slideshow) {
        logger.debug("Editing slideshow", id);

        Slideshow storedSlideshow = slideshowService.getSlideshow(id);

        storedSlideshow.setName(slideshow.getName());

        slideshowService.saveSlideshow(storedSlideshow);
    }

    @RequestMapping(value = "/{id}", method = RequestMethod.DELETE, produces = {"application/json"})
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteSlideshow(@PathVariable Long id) {
        logger.debug("Deleting slideshow", id);

        slideshowService.deleteSlideshow(id);
    }

    @GetMapping(params = { "page", "size" })
    public Page<Slideshow> getAllSlideshows(@RequestParam(name = "page", defaultValue = "0", required = false) int page,
                                  @RequestParam(name = "size", defaultValue = "10", required = false) int size, UriComponentsBuilder uriBuilder,
                                  HttpServletResponse response) {
        Pageable pageable = PageRequest.of(page, size, Sort.by(Sort.Order.desc("createdAt")));
        return slideshowService.listAllByPage(pageable);
    }
}
