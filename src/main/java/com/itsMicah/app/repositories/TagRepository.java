package com.itsMicah.app.repositories;

import com.itsMicah.app.domain.Tag;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.PagingAndSortingRepository;
import org.springframework.data.repository.query.Param;

public interface TagRepository extends PagingAndSortingRepository<Tag, Long> {
    Tag findById(long id);

//    @Query("SELECT n FROM tag WHERE name = :name")
    Tag findByName(String name);

    Page<Tag> findAll(Pageable pageable);

    void deleteById(long id);
}