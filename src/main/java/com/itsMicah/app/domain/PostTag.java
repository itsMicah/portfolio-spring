package com.itsMicah.app.domain;


import javax.persistence.*;
import javax.validation.constraints.NotNull;

@Entity
@Table(name = PostTag.tableName)
public class PostTag {

    public static final String tableName = "post_tags";

    public PostTag() { }

    public PostTag(Long postId, Long tagId) {
        this.postId = postId;
        this.tagId = tagId;
    }

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotNull()
    @Column(name="post_id", nullable = false)
    private Long postId;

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
        return postId;
    }

    public void setPostId(Long postId) {
        this.postId = postId;
    }

    public Long getTagId() {
        return tagId;
    }

    public void setTagId(Long tagId) {
        this.tagId = tagId;
    }
}
