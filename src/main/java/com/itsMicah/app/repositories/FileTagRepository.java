package com.itsMicah.app.repositories;

import com.itsMicah.app.domain.PostTag;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.PagingAndSortingRepository;
import org.springframework.data.repository.query.Param;

import javax.transaction.Transactional;
import java.util.List;
import java.util.Optional;

public interface FileTagRepository extends PagingAndSortingRepository<PostTag, Long> {
//    @Query(value = "SELECT * FROM post_tags WHERE post_id = :postId AND tag_id = :tagId", nativeQuery = true)
//    Optional<PostTag> findPostTagByRelation(@Param("postId") Long postId, @Param("tagId") Long tagId);
//
//    @Query(value = "SELECT * FROM post_tags WHERE tag_id = :tagId", nativeQuery = true)
//    List<PostTag> findPostTagsById(@Param("tagId") Long tagId);
//
//    @Transactional
//    @Modifying
//    @Query(value = "DELETE FROM post_tags WHERE  post_id = :postId", nativeQuery = true)
//    void deletePostTagsByPostId(@Param("postId") Long postId);
}