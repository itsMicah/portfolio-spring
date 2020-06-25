package com.itsMicah.app.repositories;

    import com.itsMicah.app.domain.SlideshowSlide;
    import org.springframework.data.domain.Page;
    import org.springframework.data.domain.Pageable;
    import org.springframework.data.repository.PagingAndSortingRepository;
    import java.util.Optional;

public interface SlideshowSlideRepository  extends PagingAndSortingRepository<SlideshowSlide, Long> {

    Optional<SlideshowSlide> findById(Long id);

    Page<SlideshowSlide> findAll(Pageable pageable);

    void deleteById(Long id);

}
