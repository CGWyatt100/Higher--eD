package com.techelevator.mapper;
import com.techelevator.model.Homework;
import org.springframework.jdbc.core.RowMapper;

import java.sql.ResultSet;
import java.sql.SQLException;

/**
 * Maps a SQL result row to a Homework object.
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

    public class HomeworkRowMapper implements RowMapper<Homework> {

        @Override
        public Homework mapRow(ResultSet rs, int rowNum) throws SQLException {
            Homework homework= new Homework();

            //These are the teacher/admin homework implementations.
            homework.setHomeworkId(rs.getInt("homework_id"));
            homework.setCurriculumId(rs.getInt("curriculum_id"));
            homework.setAssignedBy(rs.getInt("assigned_by"));
            homework.setAssignedAt(rs.getTimestamp("assigned_at"));
            homework.setAssignmentTitle(rs.getString("assignment_title"));
            homework.setAssignmentDescription(rs.getString("assignment_description"));

            //These are the student/user homework implementations.
            homework.setSubmittedBy(rs.getInt("submitted_by"));
            homework.setSubmittedAt(rs.getTimestamp("submitted_at"));
            homework.setSubmissionContent(rs.getString("submission_content"));
            homework.setGrade(rs.getInt("grade"));
            homework.setFeedback(rs.getString("feedback"));
            homework.setGradedAt(rs.getTimestamp("graded_at"));
            return homework;
        }

    }

