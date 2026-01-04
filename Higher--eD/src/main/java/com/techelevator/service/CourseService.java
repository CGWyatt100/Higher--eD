package com.techelevator.service;

import com.techelevator.model.Course;

import java.util.List;

public interface CourseService {
    List<Course> getAllCourses();

    Course getCourseById(int id);


    Course createCourse(Course course);

    Course updateCourse(int id, Course course);

    void deleteCourse(int id);


}
