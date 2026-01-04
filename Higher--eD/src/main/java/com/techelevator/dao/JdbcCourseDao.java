package com.techelevator.dao;

import com.techelevator.exception.DaoException;
import com.techelevator.mapper.CourseRowMapper;
import com.techelevator.model.Course;
import org.springframework.dao.DataAccessException;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Component;

import java.util.List;
@Component
public class JdbcCourseDao implements CourseDao {

    private final CourseRowMapper mapper = new CourseRowMapper();

    private final JdbcTemplate jdbcTemplate;

    public JdbcCourseDao(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    @Override
    //retrieves a list of Course objects from a database
    public List<Course> getCourses() {
        //Defines a multi-line SQL query """
        String sql = """
                    SELECT course_id, title, description, difficulty_level, cost, teacher_id, created_at
                    FROM courses
                    ORDER BY course_id
                """;

        try {
            //Executes the SQL query using Spring's JdbcTemplate.
            //query(...) is used to retrieve multiple rows
            //sql: the SQL query string.
            //mapper: an instance of your custom RowMapper that maps each row of the result
            // set to a Course object.
            //The result is a List<Course> which is returned directly.
            return jdbcTemplate.query(sql, mapper);
        } catch (DataAccessException e) {
            throw new DaoException("Error retrieving courses from the database", e);
        }


    }


    @Override
    public Course getCourseById(int courseId) {

        String sql = """
                    SELECT course_id, title, description, difficulty_level, cost, teacher_id, created_at
                    FROM courses
                    WHERE course_id = ?
                """;

        try {
            //Executes the SQL query using Spring’s JdbcTemplate.
            //queryForObject is used when you expect exactly one row to be returned.
            //sql: the query string.
            //new CourseRowMapper(): an instance of your custom RowMapper that converts a row from the result set
            // into a Course object.
            //courseId: the value that replaces the ? in the SQL query.
            return jdbcTemplate.queryForObject(sql, mapper, courseId);

        } catch (EmptyResultDataAccessException e) {
            return null;

        } catch (DataAccessException e) {
            throw new DaoException("Error retrieving course with ID " + courseId, e);
        }
    }


    @Override
    public Course createCourse(Course course) {
        String sql = """
            INSERT INTO courses (title, description, difficulty_level, cost, teacher_id, created_at)
            VALUES (?, ?, ?, ?, ?, ?)
            RETURNING course_id
        """;

        try {
            Integer newCourseId = jdbcTemplate.queryForObject(
                    sql,
                    Integer.class,
                    course.getTitle(),
                    course.getDescription(),
                    course.getDifficultyLevel(),
                    course.getCost(),
                    course.getTeacherId(),
                    course.getCreatedAt()
            );
            course.setCourseId(newCourseId);
            return getCourseById(newCourseId);
        } catch (DataIntegrityViolationException e) {
            throw new DaoException("Error creating new course", e);
        }
    }

    @Override
    public Course updateCourse(Course course) {
        String sql = """
            UPDATE courses
               SET title = ?,
                   description = ?,
                   difficulty_level = ?,
                   cost = ?,
                   teacher_id = ?,
                   created_at = ?
             WHERE course_id = ?
        """;

        try {
            int rowsAffected = jdbcTemplate.update(
                    sql,
                    course.getTitle(),
                    course.getDescription(),
                    course.getDifficultyLevel(),
                    course.getCost(),
                    course.getTeacherId(),
                    course.getCreatedAt(),
                    course.getCourseId()
            );

            if (rowsAffected == 0) {
                throw new DaoException("Course with ID " + course.getCourseId() + " not found for update.");
            }

            return getCourseById(course.getCourseId());
        } catch (DataAccessException e) {
            throw new DaoException("Error updating course with ID " + course.getCourseId(), e);
        }
    }


    @Override
    public int deleteCourse(int id) {
    String sql = "DELETE FROM courses WHERE course_id = ?";
        try {
        int rowsAffected = jdbcTemplate.update(sql, id);
        if (rowsAffected == 0) {
            throw new DaoException("Course not found: id=" + id);
        }
        return rowsAffected;
    } catch (DataAccessException e) {
        throw new DaoException("Error deleting course with ID " + id, e);
    }
    }


}







   /* private Course mapRowToCourse(SqlRowSet rs) {
        Course course = new Course();
        course.setCourseId(rs.getInt("course_id"));
        course.setTitle(rs.getString("title"));
        course.setDescription(rs.getString("description"));
        course.setDifficultyLevel(rs.getString("difficulty_level"));
        course.setCost(String.valueOf(rs.getBigDecimal("cost")));
        course.setTeacherId(rs.getInt("teacher_id"));
        course.setCreatedAt(rs.getTimestamp("created_at"));
        return course;
    }
}



*/
