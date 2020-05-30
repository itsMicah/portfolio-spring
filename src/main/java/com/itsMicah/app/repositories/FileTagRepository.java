package com.itsMicah.app.repositories;

import com.itsMicah.app.domain.FileTag;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.PagingAndSortingRepository;
import org.springframework.data.repository.query.Param;

import javax.transaction.Transactional;
import java.util.List;
import java.util.Optional;

public interface FileTagRepository extends PagingAndSortingRepository<FileTag, Long> {
    @Query(value = "SELECT * FROM file_tags WHERE file_id = :fileId AND tag_id = :tagId", nativeQuery = true)
    Optional<FileTag> findFileTagByRelation(@Param("fileId") Long fileId, @Param("tagId") Long tagId);

    @Query(value = "SELECT * FROM file_tags WHERE tag_id = :tagId", nativeQuery = true)
    List<FileTag> findFileTagsById(@Param("tagId") Long tagId);

    @Transactional
    @Modifying
    @Query(value = "DELETE FROM file_tags WHERE  file_id = :fileId", nativeQuery = true)
    void deleteFileTagsByFileId(@Param("fileId") Long fileId);
}