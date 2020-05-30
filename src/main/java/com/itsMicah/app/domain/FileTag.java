package com.itsMicah.app.domain;


import javax.persistence.*;
import javax.validation.constraints.NotNull;

@Entity
@Table(name = FileTag.tableName)
public class FileTag {

    public static final String tableName = "file_tags";

    public FileTag() { }

    public FileTag(Long fileId, Long tagId) {
        this.fileId = fileId;
        this.tagId = tagId;
    }

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotNull()
    @Column(name="file_id", nullable = false)
    private Long fileId;

    @NotNull()
    @Column(name="tag_id", nullable = false)
    private Long tagId;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getPostId() {
        return fileId;
    }

    public void setPostId(Long fileId) {
        this.fileId = fileId;
    }

    public Long getTagId() {
        return tagId;
    }

    public void setTagId(Long tagId) {
        this.tagId = tagId;
    }
}
