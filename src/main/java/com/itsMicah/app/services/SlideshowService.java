package com.itsMicah.app.services;

import com.itsMicah.app.domain.Slide;
import com.itsMicah.app.domain.Slideshow;
import com.itsMicah.app.exceptions.SlideshowNotFoundException;
import com.itsMicah.app.repositories.SlideRepository;
import com.itsMicah.app.repositories.SlideshowRepository;
import com.itsMicah.app.repositories.SlideshowSlideRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.HashSet;
import java.util.Optional;

@Service
public class SlideshowService {

    Logger logger = LoggerFactory.getLogger(SlideshowService.class);

    SlideService slideService;
    SlideRepository slideRepository;
    SlideshowRepository slideshowRepository;
    SlideshowSlideRepository slideshowSlideRepository;

    public SlideshowService() { }

    @Autowired
    public SlideshowService(SlideService slideService, SlideRepository slideRepository, SlideshowRepository slideshowRepository, SlideshowSlideRepository slideshowSlideRepository) {
        this.slideService = slideService;
        this.slideRepository = slideRepository;
        this.slideshowRepository = slideshowRepository;
        this.slideshowSlideRepository = slideshowSlideRepository;
    }

    public Slideshow saveSlideshow(Slideshow slideshow) {
        return slideshowRepository.save(slideshow);
    }

    public Slideshow getSlideshow(Long id) {
        Optional<Slideshow> slideshow = slideshowRepository.findById(id);
        if (! slideshow.isPresent()) {
            throw new SlideshowNotFoundException(id);
        }
        return slideshow.get();
    }

    public Slideshow getSlideshowByName(String name) {
        Optional<Slideshow> slideshow = slideshowRepository.findByName(name);
        if (! slideshow.isPresent()) {
            throw new SlideshowNotFoundException(name);
        }
        return slideshow.get();
    }

    public void deleteSlideshow(Long id) {
        slideshowRepository.deleteById(id);
    }

    public Page<Slideshow> listAllByPage(Pageable page) {
        return slideshowRepository.findAll(page);
    }

    public Slideshow setSlides(Slideshow slideshow) {
        Iterable<Long> iterableIds = slideshow.getSlideIds();
        Iterable<Slide> iterableSlides = slideService.getSlidesById(iterableIds);
        HashSet<Slide> slides = new HashSet<Slide>();
        if (iterableSlides != null) {
            iterableSlides.forEach(slides::add);
        }
        slides.addAll(slideshow.getSlides());
        slideshow.setSlides(slides);
        return slideshow;
    }
}
