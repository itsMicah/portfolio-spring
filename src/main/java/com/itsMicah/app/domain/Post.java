package com.itsMicah.app.domain;

import javax.persistence.*;
import javax.validation.constraints.NotNull;

@Entity
@Table(name = Post.tableName)
public class Post {

    public static final String tableName = "post";

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    @NotNull(message = "Title is required")
    @Column(nullable = false)
    private String title;

    @NotNull(message = "Body is required")
    @Column(nullable = false)
    private String body;

    private String subtitle;

    @Column(nullable = false)
    private String created;

    @Column(nullable = false)
    private String updated;

    public Post() {}

    public Post(String title, String body) {
        this.title = title;
        this.body = body;
    }

    public long getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getBody() {
        return body;
    }

    public void setBody(String body) {
        this.body = body;
    }

    public String getSubtitle() { return subtitle; }

    public String getCreated() { return created; }

    public void setSubtitle(String subtitle) { this.subtitle = subtitle; }

    public String getUpdated() { return updated; }

    public void setUpdated(String updated) { this.updated = updated; }

}
