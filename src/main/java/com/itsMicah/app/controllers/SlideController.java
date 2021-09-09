package com.itsMicah.app.controllers;

import com.itsMicah.app.domain.Slide;
import com.itsMicah.app.domain.Slideshow;
import com.itsMicah.app.services.SlideService;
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
@RequestMapping("/slide")
class SlideController {

    Logger logger = LoggerFactory.getLogger(SlideController.class);

    SlideService slideService;

    public SlideController(SlideService slideService) {
        this.slideService = slideService;
    }

    @PostMapping()
    @ResponseStatus(HttpStatus.CREATED)
    public Long createSlide(@Valid @RequestBody Slide slide) {
        slide = slideService.saveSlide(slide);
        return slide.getId();
    }

    @RequestMapping(value = "/{id}", method = RequestMethod.GET, produces = {"application/json"})
    @ResponseStatus(HttpStatus.OK)
    @ResponseBody
    public Slide getSlide(@PathVariable Long id) {
        logger.debug("Get slide by id", id);

        return slideService.getSlide(id);
    }

    @RequestMapping(value = "/{id}", method = RequestMethod.PUT, produces = {"application/json"})
    @ResponseStatus(HttpStatus.NO_CONTENT)
    @ResponseBody
    public void editSlide(@PathVariable Long id, @Valid @RequestBody Slide slide) {
        logger.debug("Edit slide by id", id);

        Slide storedSlide = slideService.getSlide(id);
        storedSlide.setLocation(slide.getLocation());
        storedSlide.setLink(slide.getLink());

        slideService.saveSlide(slide);
    }

    @RequestMapping(value = "/{id}", method = RequestMethod.DELETE, produces = {"application/json"})
    @ResponseStatus(HttpStatus.NO_CONTENT)
    @ResponseBody
    public void deleteSlide(@PathVariable Long id) {
        logger.debug("Delete slide by id", id);

        slideService.deleteSlide(id);
    }

    @GetMapping(params = { "page", "size" })
    public Page<Slide> getAllSlides(@RequestParam(name = "page", defaultValue = "0", required = false) int page,
                                            @RequestParam(name = "size", defaultValue = "10", required = false) int size, UriComponentsBuilder uriBuilder,
                                            HttpServletResponse response) {
        Pageable pageable = PageRequest.of(page, size, Sort.by(Sort.Order.desc("createdAt")));
        return slideService.listAllByPage(pageable);
    }
}
