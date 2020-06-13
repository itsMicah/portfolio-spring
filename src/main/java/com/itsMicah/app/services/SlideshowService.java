package com.itsMicah.app.services;

import com.itsMicah.app.domain.Slideshow;
import com.itsMicah.app.exceptions.SlideshowNotFoundException;
import com.itsMicah.app.repositories.SlideshowRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class SlideshowService {

    SlideshowRepository slideshowRepository;

    public SlideshowService(SlideshowRepository slideshowRepository) {
        this.slideshowRepository = slideshowRepository;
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

    public void deleteSlideshow(Long id) {
        slideshowRepository.deleteById(id);
    }

    public Page<Slideshow> listAllByPage(Pageable page) {
        return slideshowRepository.findAll(page);
    }
}
