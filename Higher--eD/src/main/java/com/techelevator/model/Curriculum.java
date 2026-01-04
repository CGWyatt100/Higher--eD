package com.techelevator.model;



public class Curriculum {

    private int curriculumId;
    private int courseId;
    private String dayLabel;
    private String instruction;

    public Curriculum(int curriculumId, int courseId, String dayLabel, String instruction) {
        this.curriculumId = curriculumId;
        this.courseId = courseId;
        this.dayLabel = dayLabel;
        this.instruction = instruction;
    }

    public Curriculum() {

    }

    public int getCurriculumId() {
        return curriculumId;
    }

    public void setCurriculumId(int curriculumId) {
        this.curriculumId = curriculumId;
    }

    public int getCourseId() {
        return courseId;
    }

    public void setCourseId(int courseId) {
        this.courseId = courseId;
    }

    public String getDayLabel() {
        return dayLabel;
    }

    public void setDayLabel(String dayLabel) {
        this.dayLabel = dayLabel;
    }

    public String getInstruction() {
        return instruction;
    }

    public void setInstruction(String instruction) {
        this.instruction = instruction;
    }


    //This toString() method is a custom override that defines how the object is represented
    //as a string — typically used for logging, debugging, or printing.
    @Override
    public String toString() {
        return "Curriculum{" +
                "curriculumId=" + curriculumId +
                ", courseId=" + courseId +
                ", dayLabel=" + dayLabel + '\'' +
                ", instruction=" + instruction + '\'' +
                '}';
    }
}
