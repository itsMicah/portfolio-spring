package com.itsMicah.app.repositories;

import com.itsMicah.app.domain.PostTag;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.PagingAndSortingRepository;
import org.springframework.data.repository.query.Param;

public interface PostTagRepository extends PagingAndSortingRepository<PostTag, Long> {
    @Query("SELECT postId, tagId FROM PostTag WHERE postId = :postId AND tagId = :tagId")
    PostTag findPostTagByRelation(@Param("postId") long postId, @Param("tagId") long tagId);
}