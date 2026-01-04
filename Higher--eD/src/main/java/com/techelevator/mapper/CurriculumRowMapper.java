package com.techelevator.mapper;

import com.techelevator.model.Curriculum;
import org.springframework.jdbc.core.RowMapper;

import java.sql.ResultSet;
import java.sql.SQLException;

/**
 * Maps a SQL result row to a Curriculum object.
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

public class CurriculumRowMapper implements RowMapper<Curriculum> {

    @Override
    public Curriculum mapRow(ResultSet rs, int rowNum) throws SQLException {
        Curriculum curriculum= new Curriculum();
        curriculum.setCurriculumId(rs.getInt("curriculum_id"));
        curriculum.setCourseId(rs.getInt("course_id"));
        curriculum.setDayLabel(rs.getString("day_label"));
        curriculum.setInstruction(rs.getString("instruction"));
        return curriculum;
    }
}
