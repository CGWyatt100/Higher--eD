package com.techelevator.dao;

import com.techelevator.exception.DaoException;
import com.techelevator.mapper.CourseRowMapper;
import com.techelevator.mapper.CurriculumRowMapper;
import com.techelevator.model.Course;
import com.techelevator.model.Curriculum;
import org.springframework.dao.DataAccessException;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.jdbc.CannotGetJdbcConnectionException;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.jdbc.support.rowset.SqlRowSet;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Component;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

@Component
public class JdbcCurriculumDao implements CurriculumDao{

    private final CurriculumRowMapper mapper = new CurriculumRowMapper();

    private final JdbcTemplate jdbcTemplate;


    public JdbcCurriculumDao(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }
    @Override
    public List<Curriculum> getAllCurriculum() {
        List<Curriculum> curriculum = new ArrayList<>();
        String sql = """
                    SELECT curriculum_id, course_id, day_label, instruction
                    FROM curriculum
                    ORDER BY curriculum_id
                """;

        try {
            return jdbcTemplate.query(sql, mapper);
        } catch (DataAccessException e) {
            throw new DaoException("Error retrieving curriculum from the database", e);
        }

        
    }

    @Override
    public Curriculum getCurriculumById(int id) {

        Curriculum curriculum = null;
        String sql = "SELECT curriculum_id, course_id, day_label, instruction " +
                "FROM curriculum " +
                "WHERE curriculum_id = ?";
        try {
            //Executes the SQL query using Spring’s JdbcTemplate.
            //queryForObject is used when you expect exactly one row to be returned.
            //sql: the query string.
            //new CourseRowMapper(): an instance of your custom RowMapper that converts a row from the result set
            // into a Course object.
            //courseId: the value that replaces the ? in the SQL query.
            return jdbcTemplate.queryForObject(sql, mapper, id);

        } catch (EmptyResultDataAccessException e) {
            return null;

        } catch (DataAccessException e) {
            throw new DaoException("Error retrieving curriculum with ID " + id, e);
        }
    }

    @Override
    public Curriculum createCurriculum(Curriculum curriculum) {

        String sql = """
            INSERT INTO curriculum (course_id, day_label, instruction)
            VALUES (?, ?, ?)
            RETURNING curriculum_id
        """;

        try {
            Integer newCurriculumId = jdbcTemplate.queryForObject(
                    sql,
                    Integer.class,
                    curriculum.getCourseId(),
                    curriculum.getDayLabel(),
                    curriculum.getInstruction()

            );
            curriculum.setCurriculumId(newCurriculumId);
            return getCurriculumById(newCurriculumId);
        } catch (DataIntegrityViolationException e) {
            throw new DaoException("Error creating new curriculum", e);
        }
    }

    @Override
    public Curriculum updateCurriculum(Curriculum curriculum) {
        String sql = """
            UPDATE curriculum
               SET course_id = ?,
                   day_label = ?,
                   instruction = ?    
             WHERE curriculum_id = ?
        """;

        try {
            int rowsAffected = jdbcTemplate.update(
                    sql,
                    curriculum.getCourseId(),
                    curriculum.getDayLabel(),
                    curriculum.getInstruction(),
                    curriculum.getCurriculumId()

            );

            if (rowsAffected == 0) {
                throw new DaoException("Curriculum with ID " + curriculum.getCurriculumId() + " not found for update.");
            }

            return getCurriculumById(curriculum.getCurriculumId());
        } catch (DataAccessException e) {
            throw new DaoException("Error updating curriculum with ID " + curriculum.getCurriculumId(), e);
        }
    }

    @Override
    public int deleteCurriculum(int id) {
        String sql = "DELETE FROM curriculum WHERE curriculum_id = ?";
        try {
            int rowsAffected = jdbcTemplate.update(sql, id);
            if (rowsAffected == 0) {
                throw new DaoException("Curriculum not found: id=" + id);
            }
            return rowsAffected;
        } catch (DataAccessException e) {
            throw new DaoException("Error deleting curriculum with ID " + id, e);
        }
    }
    }


   /* public Curriculum mapRowToCurriculum(SqlRowSet rs) {
        Curriculum curriculum = new Curriculum();
        curriculum.setCurriculumId(rs.getInt("curriculum_id"));
        curriculum.setCourseId(rs.getInt("course_id"));
        curriculum.setDayLabel(rs.getString("day_label"));
        curriculum.setInstruction(rs.getString("instruction"));
        return curriculum;
    }

    */



