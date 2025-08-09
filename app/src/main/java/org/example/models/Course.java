package org.example.models;

import org.example.converters.UUIDAttributeConverter;
import org.hibernate.annotations.GenericGenerator;
import java.util.UUID;
import jakarta.persistence.*;

@Entity
@Table(name = "Courses")
public class Course {
    @Id
    @GeneratedValue(generator = "uuid2")
    @GenericGenerator(name = "uuid2", strategy = "uuid2")
    @Column(columnDefinition = "VARCHAR(36)")
    @Convert(converter = UUIDAttributeConverter.class)
    private UUID id;

    @Column(nullable = false, unique = true)
    private String title;

    @Column(nullable = true, unique = false)
    private String description;

    @Version
    @Column(name = "version")
    private int version;

    public Course() {}

    public Course(UUID id, String title, String description) {
        this.id = id;
        this.title = title;
        this.description = description;
    }

    public UUID getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }
}