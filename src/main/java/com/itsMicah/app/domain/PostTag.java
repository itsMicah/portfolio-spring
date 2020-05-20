package com.itsMicah.app.domain;


import javax.persistence.*;
import javax.validation.constraints.NotNull;

@Entity
@Table(name = PostTag.tableName)
public class PostTag {

    public static final String tableName = "post_tags";

    public PostTag() { }

    public PostTag(long postId, long tagId) {
        this.postId = postId;
        this.tagId = tagId;
    }

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    @NotNull()
    @Column(name="post_id", nullable = false)
    private long postId;

    @NotNull()
    @Column(name="tag_id", nullable = false)
    private long tagId;

    public long getId() {
        return id;
    }

    public long getPostId() {
        return postId;
    }

    public void setPostId(long postId) {
        this.postId = postId;
    }

    public long getTagId() {
        return tagId;
    }

    public void setTagId(long tagId) {
        this.tagId = tagId;
    }

}
