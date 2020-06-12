package com.itsMicah.app.services;

import com.itsMicah.app.domain.Slideshow;
import com.itsMicah.app.repositories.SlideshowRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class SlideshowService {

    SlideshowRepository slideshowRepository;

    @Autowired
    public SlideshowService() { }

    public Slideshow saveSlideshow(Slideshow slideshow) {
        return slideshowRepository.save(slideshow);
    }

    public Optional<Slideshow> getSlideshow(Long id) {
        return slideshowRepository.findById(id);
    }

    public void deleteSlideshow(Long id) {
        slideshowRepository.deleteById(id);
    }

    public Page<Slideshow> listAllByPage(Pageable page) {
        return slideshowRepository.findAll(page);
    }
}
