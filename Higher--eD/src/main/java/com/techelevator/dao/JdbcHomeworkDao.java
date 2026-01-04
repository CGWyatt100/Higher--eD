package com.techelevator.dao;

import com.techelevator.exception.DaoException;
import com.techelevator.mapper.CurriculumRowMapper;
import com.techelevator.mapper.HomeworkRowMapper;
import com.techelevator.model.Curriculum;
import com.techelevator.model.Homework;
import org.springframework.dao.DataAccessException;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
public class JdbcHomeworkDao implements HomeworkDao {

    private final HomeworkRowMapper mapper = new HomeworkRowMapper();

    private final JdbcTemplate jdbcTemplate;

    public JdbcHomeworkDao(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }


        @Override
        public List<Homework> getHomework() {
            List<Homework> homework = new ArrayList<>();
            String sql = """
                        SELECT homework_id, curriculum_id, assigned_by, assigned_at, assignment_title, 
                        assignment_description, submitted_by, submitted_at, submission_content, grade, feedback, graded_at
                        FROM homework
                        ORDER BY homework_id
                    """;

            try {
                return jdbcTemplate.query(sql, mapper);
            } catch (DataAccessException e) {
                throw new DaoException("Error retrieving homework from the database", e);
            }


        }

    @Override
    public Homework getHomeworkById(int id) {
        Homework homework = null;
        String sql = "SELECT homework_id, curriculum_id, assigned_by, assigned_at, assignment_title, \n" +
                "assignment_description, submitted_by, submitted_at, submission_content, grade, feedback, graded_at " +
                "FROM homework " +
                "WHERE homework_id = ?";
        try {
            //Executes the SQL query using Spring’s JdbcTemplate.
            //queryForObject is used when you expect exactly one row to be returned.
            //sql: the query string.
            //new HomeworkRowMapper(): an instance of your custom RowMapper that converts a row from the result set
            // into a Homework object.
            //courseId: the value that replaces the ? in the SQL query.
            return jdbcTemplate.queryForObject(sql, mapper, id);

        } catch (EmptyResultDataAccessException e) {
            return null;

        } catch (DataAccessException e) {
            throw new DaoException("Error retrieving homework with ID " + id, e);
        }
    }

    @Override
    public Homework createHomework(Homework homework) {

        String sql = """
            INSERT INTO homework (curriculum_id, assigned_by, assigned_at, assignment_title, assignment_description, 
            submitted_by, submitted_at, submission_content, grade, feedback, graded_at)
            VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)
            RETURNING homework_id
        """;

        try {
            Integer newHomeworkId = jdbcTemplate.queryForObject(
                    sql,
                    Integer.class,
                    homework.getCurriculumId(),
                    homework.getAssignedBy(),
                    homework.getAssignedAt(),
                    homework.getAssignmentTitle(),
                    homework.getAssignmentDescription(),
                    homework.getSubmittedBy(),
                    homework.getSubmittedAt(),
                    homework.getSubmissionContent(),
                    homework.getGrade(),
                    homework.getFeedback(),
                    homework.getGradedAt()
            );
            homework.setHomeworkId(newHomeworkId);
            return getHomeworkById(newHomeworkId);
        } catch (DataIntegrityViolationException e) {
            throw new DaoException("Error creating new homework assignment", e);
        }

    }


    @Override
    public Homework updateHomework(Homework homework) {

            String sql = """
            UPDATE homework
               SET curriculum_id = ?,
                   assigned_by = ?,
                   assigned_at = ?,
                   assignment_title = ?,
                   assignment_description = ?,
                   submitted_by = ?,
                   submitted_at = ?,
                   submission_content = ?,
                   grade = ?,
                   feedback = ?,
                   graded_at = ?    
             WHERE homework_id = ?
        """;

            try {
                int rowsAffected = jdbcTemplate.update(
                        sql,
                        homework.getCurriculumId(),
                        homework.getAssignedBy(),
                        homework.getAssignedAt(),
                        homework.getAssignmentTitle(),
                        homework.getAssignmentDescription(),
                        homework.getSubmittedBy(),
                        homework.getSubmittedAt(),
                        homework.getSubmissionContent(),
                        homework.getGrade(),
                        homework.getFeedback(),
                        homework.getGradedAt(),
                        homework.getHomeworkId()
                );

                if (rowsAffected == 0) {
                    throw new DaoException("Curriculum with ID " + homework.getHomeworkId() + " not found for update.");
                }

                return getHomeworkById(homework.getHomeworkId());
            } catch (DataAccessException e) {
                throw new DaoException("Error updating homework with ID " + homework.getHomeworkId(), e);
            }
        }


    @Override
    public int deleteHomework(int id) {

            String sql = "DELETE FROM homework WHERE homework_id = ?";
            try {
                return jdbcTemplate.update(sql, id);
            } catch (DataAccessException e) {
                throw new DaoException("Error deleting homework with ID " + id, e);
            }
    }
}




