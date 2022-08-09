package com.itsMicah.app.domain;

import javax.persistence.*;
import javax.validation.constraints.NotNull;

@Entity
@Table(name = File.tableName)
public class File {

    public static final String tableName = "file";
    private static final String baseUrl = "http://localhost:8080/public";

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

    @Column()
    private String path;

    public File() { }

    public File(String baseName, String type, String title) {
        long timestamp = System.currentTimeMillis();
        this.name = String.format("%s-%s", timestamp, baseName);
        this.type = type;
        this.title = title;
        this.path = "https://portfolio-bucket.nyc3.digitaloceanspaces.com/micerbeats-live-events/" + this.name;
    }


    public File(String baseName, String type, String description, String title) {
        long timestamp = System.currentTimeMillis();
        this.name = String.format("%s-%s", timestamp, baseName);
        this.type = type;
        this.description = description;
        this.title = title;
        this.path = System.getenv("BUCKET_URL") + "image/" + this.name + "." + this.type;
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

    public String getFileName() {
        return name + "." + type;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getPath() {
        return path;
    }

    public void setPath(String path) {
        this.path = path;
    }
}
