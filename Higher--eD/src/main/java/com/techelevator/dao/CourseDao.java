package com.techelevator.dao;

import com.techelevator.model.Course;

import java.util.List;

public interface CourseDao {

    List<Course> getCourses();

    Course getCourseById(int id);

    Course createCourse(Course course);

    Course updateCourse(Course course);

    int deleteCourse(int id);

}
