package com.itsMicah.app.domain;

import javax.persistence.*;
import javax.validation.constraints.NotNull;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Entity
@Table(name = Post.tableName)
public class Post extends Auditable<String> {

    public static final String tableName = "post";

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotNull(message = "Title is required")
    @Column(nullable = false)
    private String title;

    @NotNull(message = "Body is required")
    @Column(nullable = false)
    private String body;

    @Column()
    private String subtitle;

    @Column()
    private String youtubeVideoId;

    @Column()
    private String soundCloudUrl;

    @Column()
    private String preview;

    @Column()
    private Boolean featured;

    @Transient
    private List<String> labelTags;

    public List<String> getLabelTags() {
        return labelTags;
    }

    public void setLabelTags(List<String> labelTags) {
        this.labelTags = labelTags;
    }

    public Set<Tag> getTags() {
        return tags;
    }

    public void setTags(Set<Tag> tags) {
        this.tags = tags;
    }

    @ManyToMany(fetch = FetchType.LAZY,
            cascade = {
                    CascadeType.PERSIST,
                    CascadeType.MERGE
            })
    @JoinTable(name = "post_tags",
            joinColumns = { @JoinColumn(name = "post_id") },
            inverseJoinColumns = { @JoinColumn(name = "tag_id") })
    private Set<Tag> tags = new HashSet<>();

    @OneToOne()
    @JoinColumn(name = "slideshow_id", referencedColumnName = "id")
    private Slideshow slideshow;

    @Transient
    private Long slideshowId;

    public Post() { }

    public Post(String title, String body, String subtitle) {
        this.title = title;
        this.subtitle = subtitle;
        this.body = body;
    }

    public Long getId() {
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

    public void setSubtitle(String subtitle) { this.subtitle = subtitle; }

    public String getYoutubeVideoId() {
        return youtubeVideoId;
    }

    public void setYoutubeVideoId(String youtubeVideoId) {
        this.youtubeVideoId = youtubeVideoId;
    }

    public String getPreview() {
        return preview;
    }

    public void setPreview(String preview) {
        this.preview = preview;
    }

    public Boolean getFeatured() {
        return featured;
    }

    public void setFeatured(Boolean featured) {
        this.featured = featured;
    }

    public String getSoundCloudUrl() {
        return soundCloudUrl;
    }

    public void setSoundCloudUrl(String soundCloudUrl) {
        this.soundCloudUrl = soundCloudUrl;
    }

    public Slideshow getSlideshow() {
        return slideshow;
    }

    public void setSlideshow(Slideshow slideshow) {
        this.slideshow = slideshow;
    }

    public Long getSlideshowId() {
        return slideshowId;
    }

    public void setSlideshowId(Long slideshowId) {
        this.slideshowId = slideshowId;
    }
}
