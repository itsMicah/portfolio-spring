package com.itsMicah.app.domain;

import javax.persistence.*;
import javax.validation.constraints.NotNull;

@Entity
@Table(name = SlideshowSlide.tableName)
public class SlideshowSlide {

    public static final String tableName = "slideshow_slide";

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotNull()
    @Column(name="slideshow_id", nullable = false)
    private Long slideshowId;

    @NotNull()
    @Column(name="slide_id", nullable = false)
    private Long slideId;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getSlideshowId() {
        return slideshowId;
    }

    public void setSlideshowId(Long slideshowId) {
        this.slideshowId = slideshowId;
    }

    public Long getSlideId() {
        return slideId;
    }

    public void setSlideId(Long slideId) {
        this.slideId = slideId;
    }
}
