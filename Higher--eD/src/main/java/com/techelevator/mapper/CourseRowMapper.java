package com.techelevator.mapper;

import com.techelevator.model.Course;
import org.springframework.jdbc.core.RowMapper;

import java.math.BigDecimal;
import java.sql.ResultSet;
import java.sql.SQLException;

/**
 * Maps an SQL result row to a Course object.
 * Keeping this in a separate class promotes reusability
 * and follows the Single Responsibility Principle.
 *
 * Your DAO focuses on querying the database, while the
 * mapper focuses on converting rows into objects.
 *
 * Avoids duplicating row-to-object conversion logic.
 *
 * Easier to debug mapping issues without digging through DAO logic.
 */
public class CourseRowMapper implements RowMapper<Course> {

    @Override
    public Course mapRow(ResultSet rs, int rowNum) throws SQLException {
        Course course = new Course();
        course.setCourseId(rs.getInt("course_id"));
        course.setTitle(rs.getString("title"));
        course.setDescription(rs.getString("description"));
        course.setDifficultyLevel(rs.getString("difficulty_level"));
        course.setCost((rs.getBigDecimal("cost")));
        course.setTeacherId(rs.getInt("teacher_id"));
        course.setCreatedAt(rs.getTimestamp("created_at"));
        return course;
    }
}
