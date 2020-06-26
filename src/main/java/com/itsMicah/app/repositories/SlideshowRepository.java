package com.itsMicah.app.repositories;

import com.itsMicah.app.domain.Slideshow;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.repository.PagingAndSortingRepository;

import java.util.Optional;

public interface SlideshowRepository  extends PagingAndSortingRepository<Slideshow, Long> {

    Optional<Slideshow> findById(Long id);

    Optional<Slideshow> findByName(String name);

    Page<Slideshow> findAll(Pageable pageable);

    void deleteById(Long id);

}
