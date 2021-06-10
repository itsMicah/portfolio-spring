package com.itsMicah.app.domain;

import com.sun.xml.internal.xsom.impl.scd.Iterators;

import javax.persistence.*;
import javax.validation.constraints.NotNull;
import java.util.*;

@Entity
@Table(name = Slideshow.tableName)
public class Slideshow {

    public static final String tableName = "slideshow";

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotNull(message = "Name is required")
    @Column()
    private String name;

    @Transient
    private Iterable<Long> slideIds;

    @ManyToMany(fetch = FetchType.LAZY,
            cascade = {
                    CascadeType.PERSIST
            })
    @JoinTable(name = "slideshow_slide",
            joinColumns = { @JoinColumn(name = "slide_id") },
            inverseJoinColumns = { @JoinColumn(name = "slideshow_id") })
    private Set<Slide> slides = new HashSet<>();

    private Date createdAt;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Set<Slide> getSlides() {
        return slides;
    }

    public void setSlides(Set<Slide> slides) {
        this.slides = slides;
    }

    public Iterable<Long> getSlideIds() {
        return this.slideIds;
    }

    public Iterable<Long> getIdsFromSlides() {
        List<Long> newSlideIds = new ArrayList<Long>();

        for (Slide slide : slides) {
            newSlideIds.add(slide.getId());
        }

        return newSlideIds;
    }

    public void setSlideIds(Iterable<Long> slideIds) {
        this.slideIds = slideIds;
    }
}
