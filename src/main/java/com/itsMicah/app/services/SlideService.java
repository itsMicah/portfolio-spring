package com.itsMicah.app.services;

import com.itsMicah.app.domain.Slide;
import com.itsMicah.app.exceptions.SlideNotFoundException;
import com.itsMicah.app.repositories.SlideRepository;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class SlideService {

    SlideRepository slideRepository;

    public SlideService(SlideRepository slideRepository) {
        this.slideRepository = slideRepository;
    }

    public Slide saveSlide(Slide slide) {
        return slideRepository.save(slide);
    }

    public Slide getSlide(Long id) {
        Optional<Slide> slide = slideRepository.findById(id);
        if (! slide.isPresent()) {
            throw new SlideNotFoundException(id);
        }
        return slide.get();
    }

    public void deleteSlide(Long id) {
        slideRepository.deleteById(id);
    }



}
