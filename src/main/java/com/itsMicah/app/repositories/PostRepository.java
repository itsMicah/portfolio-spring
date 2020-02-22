package com.itsMicah.app.repositories;

import java.util.List;

import com.itsMicah.app.domain.Post;
import org.springframework.data.repository.PagingAndSortingRepository;

public interface PostRepository extends PagingAndSortingRepository<Post, Long> {
    Post findById(long id);
}