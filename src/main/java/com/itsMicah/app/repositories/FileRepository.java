package com.itsMicah.app.repositories;

import com.itsMicah.app.domain.File;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.PagingAndSortingRepository;

import java.util.List;

public interface FileRepository extends PagingAndSortingRepository<File, Long> {
    @Query("SELECT DISTINCT f FROM File f JOIN Tag t ON t.name IN :tags JOIN FileTag ft ON ft.fileId = f.id AND t.id = ft.tagId")
    Page<File> searchFilesByTags(Pageable pageable, List<String> tags);
}