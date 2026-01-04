package com.techelevator.service;

import com.techelevator.dao.CourseDao;
import com.techelevator.exception.DaoException;
import com.techelevator.exception.ServiceException;
import com.techelevator.model.Course;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
//@Transactional  //Used to handle transactions within the class
public class CourseServiceImpl implements CourseService {

    private final CourseDao courseDao;

    public CourseServiceImpl(CourseDao courseDao) {
        this.courseDao = courseDao;
    }

    @Override
    //@Transactional(readOnly = true) //Make readOnly- performant for select queries during the transaction.
    public List<Course> getAllCourses() {
        return courseDao.getCourses();
    }

    @Override
    //@Transactional(readOnly = true) //Make readOnly- performant for select queries during the transaction.
    public Course getCourseById(int id) {
        Course course = courseDao.getCourseById(id);
        if (course == null) {
            throw ServiceException.notFound("Course not found: id=" + id);
    }
        return course;
    }


    @Override
    //@Transactional(readOnly = true) //Make readOnly- performant for select queries during the transaction.
    public Course createCourse(Course course) {
        try {
            return courseDao.createCourse(course);
        }catch (DaoException e) {
            // Map DAO-level details to a API-level error
            throw ServiceException.badRequest("Unable to create course: " + e.getMessage());
        }
    }

    @Override
    //@Transactional(readOnly = true) //Make readOnly- performant for select queries during the transaction.
    public Course updateCourse(int id, Course course) {
        course.setCourseId(id);
        try {
            Course updatedCourse = courseDao.updateCourse(course);
            if(updatedCourse == null) {
                throw ServiceException.notFound("Course not found: id=" + id);
            }
            return updatedCourse;
        }catch (DaoException e) {
            // If your DAO throws on FK/unique constraint, you might map to 409
            throw ServiceException.conflict("Unable to update course: " + e.getMessage());
        }
    }

    @Override
    //@Transactional(readOnly = true) //Make readOnly- performant for select queries during the transaction.
    public void deleteCourse(int id) {
        try {
            courseDao.deleteCourse(id);
        } catch (DaoException e) {
            // Decide if it’s 404 (not found) or 409 (FK constraint)
            String msg = e.getMessage() != null ? e.getMessage().toLowerCase() : "";
            if (msg.contains("not found")) {
                throw ServiceException.notFound("Location not found: id=" + id);
            }
            throw ServiceException.conflict("Unable to delete location (in use?): id=" + id);
        }
    }

}

