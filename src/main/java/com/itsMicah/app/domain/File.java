package com.itsMicah.app.domain;

import javax.persistence.*;
import javax.validation.constraints.NotNull;
import java.util.Date;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Entity
@Table(name = File.tableName)
public class File {

    public static final String tableName = "file";
    private static final String baseUrl = "http://localhost:8080/public";
    private static final String fileStorageLocation = System.getenv("PORTFOLIO_UPLOAD_FOLDER");

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotNull(message = "Name is required")
    @Column()
    private String name;

    @Column()
    private String title;

    @NotNull(message = "Type is required")
    @Column()
    private String type;

    @Column()
    private String description;

    @NotNull(message = "Path is required")
    @Column()
    private String path;

    @Transient
    private List<String> labelTags;

    private Date createdAt;

    @ManyToMany(fetch = FetchType.LAZY,
            cascade = {
                    CascadeType.PERSIST,
                    CascadeType.MERGE
            })
    @JoinTable(name = "file_tags",
            joinColumns = { @JoinColumn(name = "file_id") },
            inverseJoinColumns = { @JoinColumn(name = "tag_id") })
    private Set<Tag> tags = new HashSet<>();

    public File() { }

    public File(String baseName, String type, String description, String title) {
        long timestamp = System.currentTimeMillis();
        this.name = String.format("%s-%s", timestamp, baseName);
        this.type = type;
        this.description = description;
        this.title = title;
        this.path = String.format("%s/%s", baseUrl, getFileName());
    }

    public File(String name, String type) {
        this.name = name;
        this.type = type;
    }

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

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

    public void setPath(String path) {
        this.path = path;
    }

    public String getPublicPath() {
        return this.path;
    }

    public String getServerPath() {
        return String.format("%s/%s", fileStorageLocation, getFileName());
    }

    public String getFileName() {
        return name + "." + type;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }
}
