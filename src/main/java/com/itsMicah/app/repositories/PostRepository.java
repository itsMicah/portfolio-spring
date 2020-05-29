package com.itsMicah.app.repositories;

import com.itsMicah.app.domain.Post;
import java.util.List;
import java.util.Optional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.PagingAndSortingRepository;

public interface PostRepository extends PagingAndSortingRepository<Post, Long> {
    Optional<Post> findById(Long id);

    Page<Post> findAll(Pageable pageable);

    void deleteById(Long id);

    @Query("SELECT DISTINCT p FROM Post p JOIN Tag t ON t.name IN :tags JOIN PostTag pt ON pt.postId = p.id AND t.id = pt.tagId")
    Page<Post> searchPostsByTags(Pageable pageable, List<String> tags);
}