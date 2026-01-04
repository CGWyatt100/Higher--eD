package com.techelevator.model;

import java.sql.Timestamp;

public class Homework {

    private int homeworkId;
    private int curriculumId;
    private int assignedBy;
    private Timestamp assignedAt;
    private String assignmentTitle;
    private String assignmentDescription;
    private int submittedBy;
    private Timestamp submittedAt;
    private String submissionContent;
    private int grade;
    private String feedback;
    private Timestamp gradedAt;

    public Homework() {
    }

    public Homework(int homeworkId, int curriculumId, int assignedBy, Timestamp assignedAt, String assignmentTitle,
                    String assignmentDescription, int submittedBy, Timestamp submittedAt, String submissionContent,
                    int grade, String feedback, Timestamp gradedAt) {

        this.homeworkId = homeworkId;
        this.curriculumId = curriculumId;
        this.assignedBy = assignedBy;
        this.assignedAt = assignedAt;
        this.assignmentTitle = assignmentTitle;
        this.assignmentDescription = assignmentDescription;
        this.submittedBy = submittedBy;
        this.submittedAt = submittedAt;
        this.submissionContent = submissionContent;
        this.grade = grade;
        this.feedback = feedback;
        this.gradedAt = gradedAt;
    }

    public int getHomeworkId() {
        return homeworkId;
    }

    public void setHomeworkId(int homeworkId) {
        this.homeworkId = homeworkId;
    }

    public int getCurriculumId() {
        return curriculumId;
    }

    public void setCurriculumId(int curriculumId) {
        this.curriculumId = curriculumId;
    }

    public int getAssignedBy() {
        return assignedBy;
    }

    public void setAssignedBy(int assignedBy) {
        this.assignedBy = assignedBy;
    }

    public Timestamp getAssignedAt() {
        return assignedAt;
    }

    public void setAssignedAt(Timestamp assignedAt) {
        this.assignedAt = assignedAt;
    }

    public String getAssignmentTitle() {
        return assignmentTitle;
    }

    public void setAssignmentTitle(String assignmentTitle) {
        this.assignmentTitle = assignmentTitle;
    }

    public String getAssignmentDescription() {
        return assignmentDescription;
    }

    public void setAssignmentDescription(String assignmentDescription) {
        this.assignmentDescription = assignmentDescription;
    }

    public int getSubmittedBy() {
        return submittedBy;
    }

    public void setSubmittedBy(int submittedBy) {
        this.submittedBy = submittedBy;
    }

    public Timestamp getSubmittedAt() {
        return submittedAt;
    }

    public void setSubmittedAt(Timestamp submittedAt) {
        this.submittedAt = submittedAt;
    }

    public String getSubmissionContent() {
        return submissionContent;
    }

    public void setSubmissionContent(String submissionContent) {
        this.submissionContent = submissionContent;
    }

    public int getGrade() {
        return grade;
    }

    public void setGrade(int grade) {
        this.grade = grade;
    }

    public String getFeedback() {
        return feedback;
    }

    public void setFeedback(String feedback) {
        this.feedback = feedback;
    }

    public Timestamp getGradedAt() {
        return gradedAt;
    }

    public void setGradedAt(Timestamp gradedAt) {
        this.gradedAt = gradedAt;
    }


    //This toString() method is a custom override that defines how the object is represented
    //as a string — typically used for logging, debugging, or printing.
    @Override
    public String toString() {
        return "Homework{" +
                "homeworkId=" + homeworkId +
                ", curriculumId=" + curriculumId +
                ", assignedBy=" + assignedBy +
                ", assignedAt=" + assignedAt +
                ", assignmentTitle=" + assignmentTitle + '\'' +
                ", assignmentInstruction=" + assignmentDescription + '\'' +
                ", submittedBy=" + submittedBy +
                ", submittedAt=" + submittedAt +
                ", submissionContent=" + submissionContent + '\'' +
                ", grade=" + grade +
                ", feedback=" + feedback + '\'' +
                ", gradedAt=" + gradedAt +
                '}';
    }


}
