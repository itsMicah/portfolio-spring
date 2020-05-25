package com.itsMicah.app.repositories;

import com.itsMicah.app.domain.Tag;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.repository.PagingAndSortingRepository;

import java.util.Optional;

public interface TagRepository extends PagingAndSortingRepository<Tag, Long> {
    Optional<Tag> findById(Long id);

//    @Query("SELECT n FROM tag WHERE name = :name")
    Optional<Tag> findByName(String name);

    Page<Tag> findAll(Pageable pageable);

    void deleteById(Long id);
}