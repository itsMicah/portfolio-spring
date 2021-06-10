package com.itsMicah.app.services;

import com.google.common.collect.Iterables;
import com.itsMicah.app.controllers.FileController;
import com.itsMicah.app.domain.Slide;
import com.itsMicah.app.domain.Slideshow;
import com.itsMicah.app.exceptions.SlideNotFoundException;
import com.itsMicah.app.repositories.SlideRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.dao.InvalidDataAccessApiUsageException;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Optional;

@Service
public class SlideService {

    Logger logger = LoggerFactory.getLogger(SlideService.class);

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

//    public void associateSlides(List<String> labelTags, Long fileId) {
////        fileTagRepository.deleteFileTagsByFileId(fileId);
//        if (labelTags != null) {
//            for (String tagName : labelTags) {
//                associateFileTag(fileId, tagName);
//            }
//        }
//    }

    public Iterable<Slide> getSlidesById(Iterable<Long> slideIds) {
        try {
            return slideRepository.findAllById(slideIds);
        } catch(InvalidDataAccessApiUsageException e) {
            logger.error("Illegal Argument exception occurred while getting slides by id", e);
        }
        return null;
    }

    public Page<Slide> listAllByPage(Pageable page) {
        return slideRepository.findAll(page);
    }
}
