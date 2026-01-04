package com.techelevator.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.validation.constraints.NotBlank;

import java.math.BigDecimal;
import java.sql.Timestamp;

public class Course {

    private int courseId;

    private String title;

    private String description;

    private String difficultyLevel;

    private BigDecimal cost;

    private int teacherId;

    private Timestamp createdAt;

    public Course() { }

    public Course(int id, String title, String description, String difficultyLevel, BigDecimal cost, int teacherId,
                  Timestamp createdAt) {
        this.courseId = id;
        this.title = title;
        this.description = description;
        this.difficultyLevel = difficultyLevel;
        this.cost = cost;
        this.teacherId = teacherId;
        this.createdAt = createdAt;

    }

    public int getCourseId() {
        return courseId;
    }
    public void setCourseId(int courseId) {
        this.courseId = courseId;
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

    public String getDifficultyLevel() {
        return difficultyLevel;
    }

    public void setDifficultyLevel(String difficultyLevel) {
        this.difficultyLevel = difficultyLevel;
    }

    public BigDecimal getCost() {
        return cost;
    }

    public void setCost(BigDecimal cost) {
        this.cost = cost;
    }

    public int getTeacherId() {
        return teacherId;
    }

    public void setTeacherId(int teacherId) {
        this.teacherId = teacherId;
    }

    public Timestamp getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(Timestamp createdAt) {
        this.createdAt = createdAt;
    }


    //This toString() method is a custom override that defines how the object is represented
    //as a string — typically used for logging, debugging, or printing.
    @Override
    public String toString() {
        return "Course{" +
                "courseId=" + courseId +
                ", title=" + title + '\'' +
                ", description=" + description + '\'' +
                ", difficultyLevel=" + difficultyLevel + '\'' +
                ", cost=" + cost + '\'' +
                ", teacherId=" + teacherId +
                ", createdAt=" + createdAt +
                '}';
    }


}
