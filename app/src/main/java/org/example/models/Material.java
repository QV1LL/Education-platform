package org.example.models;

import org.example.converters.UUIDAttributeConverter;
import org.hibernate.annotations.GenericGenerator;
import java.util.UUID;
import jakarta.persistence.*;

@Entity
@Table(name = "Materials")
public class Material {
    @Id
    @GeneratedValue(generator = "uuid2")
    @GenericGenerator(name = "uuid2", strategy = "uuid2")
    @Column(columnDefinition = "VARCHAR(36)")
    @Convert(converter = UUIDAttributeConverter.class)
    private UUID id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "course_id", nullable = false, foreignKey = @ForeignKey(name = "FK_Material_Course"))
    private Course course;

    @Column(nullable = false)
    private String title;

    @Column(nullable = false)
    private String content;

    @Version
    @Column(name = "version")
    private int version;

    public Material() {}

    public Material(UUID id, Course course, String title, String content) {
        this.id = id;
        this.course = course;
        this.title = title;
        this.content = content;
    }

    public UUID getId() {
        return id;
    }

    public Course getCourse() {
        return course;
    }

    public void setCourse(Course course) {
        this.course = course;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }
}