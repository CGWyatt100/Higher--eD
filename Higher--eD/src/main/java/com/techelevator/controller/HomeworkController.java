package com.techelevator.controller;

import com.techelevator.exception.DaoException;
import com.techelevator.model.Homework;
import com.techelevator.service.HomeworkService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.security.Principal;
import java.util.List;
@CrossOrigin
@RestController
@RequestMapping("/homework")
@PreAuthorize("isAuthenticated()")

public class HomeworkController  {


    private final HomeworkService homeworkService;

    public HomeworkController(HomeworkService homeworkService) {
            this.homeworkService = homeworkService;
        }

        //Only those who have created an account can see a list of homework.
        //Also admin/teachers can see the list.
        @PreAuthorize("hasAnyRole('USER', 'ADMIN')")
        @GetMapping("")  //alternative short hand syntax
        public List<Homework> getAllHomework() {
            return homeworkService.getAllHomework();
        }

        //Both students and teachers can look up any homework by id.
        @GetMapping("/{id}")  //alternative short hand syntax
        @PreAuthorize("hasAnyRole('USER', 'ADMIN')")
        public Homework get(@PathVariable int id, Principal principal) {
            return homeworkService.getHomeworkById(id, principal.getName());
        }

        //Only logged in teachers/admins can create a homework assignment.
        @ResponseStatus(HttpStatus.CREATED)
        @PreAuthorize("hasRole('ADMIN')")
        @PostMapping("")  //alternative short hand syntax
        public Homework add(@Valid @RequestBody Homework homework, Principal principal) {
            System.out.println(principal.getName());
            return homeworkService.createHomework(homework);
        }

        //Only logged in teachers/admins can update a homework assignment.
        @PutMapping("/{id}")
        @PreAuthorize("hasRole('ADMIN')")
        public Homework updateHomework(@Valid @RequestBody Homework homework, @PathVariable int id) {
            // The id on the path takes precedence over the id in the request body, if any
            homework.setHomeworkId(id);
            try {
                Homework updatedHomework = homeworkService.updateHomework(id,homework);
                return updatedHomework;
            } catch (DaoException e) {
                throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Homework not found");
            }
        }

        //Only logged in teachers/admins can delete a homework assignment.
        @ResponseStatus(HttpStatus.NO_CONTENT)
        @DeleteMapping("/{id}")
        @PreAuthorize("hasRole('ADMIN')")
        public void delete(@PathVariable int id) {
            homeworkService.deleteHomework(id);
        }

    }
