package com.techelevator.controller;

import com.techelevator.exception.DaoException;
import com.techelevator.model.Course;
import com.techelevator.service.CourseService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.security.Principal;
import java.util.List;

@CrossOrigin
@RestController
@RequestMapping("/course")
@PreAuthorize("isAuthenticated()")

public class CourseController {

    //declare courseService
    private CourseService courseService;

    //now, the constructor
    public CourseController(CourseService courseService) {
        this.courseService = courseService;
    }

    //What if I want to look up a course by it's name?

    //Anyone can look at a list of courses.
    @PreAuthorize("permitAll()")
    @GetMapping("")
    public List<Course> courseList() {

        return courseService.getAllCourses();
    }

    //Both teachers and students can look up any available course by id.
    @GetMapping("/{id}")  //alternative short hand syntax
    @PreAuthorize("hasAnyRole('USER', 'ADMIN')")
    public Course get(@PathVariable int id) {
        Course course = courseService.getCourseById(id);
        if (course == null) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Course not found");
        } else {
            return course;
        }
    }



    //As a teacher I need the ability to create a new course.
    @ResponseStatus(HttpStatus.CREATED)
    @PostMapping("")  //alternative short hand syntax
    @PreAuthorize("hasRole('ADMIN')")
    public Course add(@Valid @RequestBody Course course, Principal principal) {
        System.out.println(principal.getName());
        return courseService.createCourse(course);
    }


    //Only a teacher/admin can update a course.
    @PutMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public Course update(@Valid @RequestBody Course course, @PathVariable int id) {
        // The id on the path takes precedence over the id in the request body, if any
        course.setCourseId(id);
        try {
            Course updatedCourse = courseService.updateCourse(id, course);
            return updatedCourse;
        } catch (DaoException e) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Course Not Found");
        }
    }

    //Only a teacher/admin can delete a course.
    @ResponseStatus(HttpStatus.NO_CONTENT)
    @RequestMapping(path = "/{id}", method = RequestMethod.DELETE)
    @PreAuthorize("hasRole('ADMIN')")
    public void delete(@PathVariable int courseId) {
        courseService.deleteCourse(courseId);
    }
}


