package com.techelevator.controller;
import com.techelevator.exception.DaoException;
import com.techelevator.model.Course;
import com.techelevator.model.Curriculum;
import com.techelevator.service.CurriculumService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.security.Principal;
import java.util.List;

@CrossOrigin
@RestController
@RequestMapping("/curriculum")
@PreAuthorize("isAuthenticated()")


public class CurriculumController {

    private CurriculumService curriculumService;

    private final JdbcTemplate jdbcTemplate;

    //now, the constructor
    public CurriculumController(CurriculumService curriculumService, JdbcTemplate jdbcTemplate) {
        this.curriculumService = curriculumService;
        this.jdbcTemplate = jdbcTemplate;
    }

    //Anyone (USER/ADMIN) can look at a list of courses.
    @GetMapping("/")
    public List<Curriculum> curriculumList() {
        return curriculumService.getAllCurriculum();
    }

    //Both logged in teachers and students can look up any available curriculum by id.
    @GetMapping("/{id}")  //alternative short hand syntax
    @PreAuthorize("hasAnyRole('USER', 'ADMIN')")
    public Curriculum get(@PathVariable int id) {
        Curriculum curriculum = curriculumService.getCurriculumById(id);
        if (curriculum == null) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Curriculum not found");
        } else {
            return curriculum;
        }
    }

    //As a teacher I need the ability to create a new course.
    @ResponseStatus(HttpStatus.CREATED)
    @PostMapping("")  //alternative short hand syntax
    @PreAuthorize("hasRole('ADMIN')")
    public Curriculum add(@Valid @RequestBody Curriculum curriculum, Principal principal) {
        System.out.println(principal.getName());
        return curriculumService.createCurriculum(curriculum);
    }

    //Only a logged in teacher/admin can update a course.
    @PutMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public Curriculum update(@Valid @RequestBody Curriculum curriculum, @PathVariable int id) {
        // The id on the path takes precedence over the id in the request body, if any
        curriculum.setCurriculumId(id);
        try {
            Curriculum updatedCurriculum = curriculumService.updateCurriculum(id, curriculum);
            return updatedCurriculum;
        } catch (DaoException e) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Curriculum Not Found");
        }
    }

    //Only a logged in teacher/admin can update a course.
    @ResponseStatus(HttpStatus.NO_CONTENT)
    @RequestMapping(path = "/{id}", method = RequestMethod.DELETE)
    @PreAuthorize("hasRole('ADMIN')")
    public void delete(@PathVariable int id) {
        curriculumService.deleteCurriculum(id);
        int rowsAffected = jdbcTemplate.update("DELETE FROM curriculum WHERE curriculum_id = ?", id);
        if (rowsAffected == 0) {
            throw new DaoException("Curriculum not found with ID " + id);
        }
    }




}
