package com.itsMicah.app.domain;

import org.apache.commons.io.FilenameUtils;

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

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotNull(message = "Name is required")
    @Column()
    private String name;

    @NotNull(message = "Type is required")
    @Column()
    private String type;

    @Column()
    private String description;

    @NotNull(message = "Location is required")
    @Column()
    private String location;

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

    public File(String baseName, String type, String description) {
        this.name = baseName;
        this.type = type;
        this.description = description;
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

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public String getFileName() {
        return name + "." + type;
    }
}
