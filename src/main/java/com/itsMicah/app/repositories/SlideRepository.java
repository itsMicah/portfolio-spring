package com.itsMicah.app.repositories;

import com.itsMicah.app.domain.Post;
import com.itsMicah.app.domain.Slide;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.PagingAndSortingRepository;

import java.util.List;
import java.util.Optional;

public interface SlideRepository  extends PagingAndSortingRepository<Slide, Long> {

    Optional<Slide> findById(Long id);

    Page<Slide> findAll(Pageable pageable);

    void deleteById(Long id);

    boolean existsById(Long id);

    @Override
    Iterable<Slide> findAllById(Iterable<Long> iterable);

    //    @Query("SELECT DISTINCT Slide FROM Slide JOIN SlideshowSlide ON SlideshowSlide.slideshowId = :slideshowId")
//    Page<Slide> getSlidesBySlideshow(Pageable pageable, Long slideshowId);

}
