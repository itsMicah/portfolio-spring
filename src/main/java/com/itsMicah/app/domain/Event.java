package com.itsMicah.app.domain;

import javax.persistence.*;
import javax.validation.constraints.NotNull;
import java.util.Date;
import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = Event.tableName)
public class Event {
    
    public static final String tableName = "events";

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotNull(message = "Title is required")
    @Column(nullable = false)
    private String title;

    @NotNull(message = "UUID is required")
    @Column(nullable = false)
    private String uuid;

    @Column()
    private String description;

    @Column()
    private String code;

    @Column()
    private Date startDate;

    @Column()
    private String eventProgram;

    @Column()
    private String eventBanner;

    @Column()
    private String eventSurvey;

    @Column()
    private Boolean raffle;

    @Column()
    private Boolean active;

    private Date createdAt;

    @ManyToMany(fetch = FetchType.LAZY,
            cascade = {
                    CascadeType.PERSIST
            })
    @JoinTable(name = "event_files",
            joinColumns = { @JoinColumn(name = "event_id") },
            inverseJoinColumns = { @JoinColumn(name = "file_id") })
    private Set<File> files = new HashSet<>();

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getUuid() {
        return uuid;
    }

    public void setUuid(String uuid) {
        this.uuid = uuid;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public Date getStartDate() {
        return startDate;
    }

    public void setStartDate(Date startDate) {
        this.startDate = startDate;
    }

    public Set<File> getFiles() {
        return files;
    }

    public void setFiles(Set<File> files) {
        this.files = files;
    }

    public String getEventProgram() {
        return eventProgram;
    }

    public void setEventProgram(String eventProgram) {
        this.eventProgram = eventProgram;
    }

    public String getEventBanner() {
        return eventBanner;
    }

    public void setEventBanner(String eventBanner) {
        this.eventBanner = eventBanner;
    }

    public String getEventSurvey() {
        return eventSurvey;
    }

    public void setEventSurvey(String eventSurvey) {
        this.eventSurvey = eventSurvey;
    }

    public Boolean getActive() {
        return active;
    }

    public void setActive(Boolean active) {
        this.active = active;
    }

    public Boolean getRaffle() {
        return raffle;
    }

    public void setRaffle(Boolean raffle) {
        this.raffle = raffle;
    }
}
