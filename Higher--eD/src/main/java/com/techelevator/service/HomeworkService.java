package com.techelevator.service;

import com.techelevator.model.Course;
import com.techelevator.model.Homework;

import java.util.List;

public interface HomeworkService {
    List<Homework> getAllHomework();
    Homework getHomeworkById(int id, String userName);
    Homework createHomework(Homework homework);
    Homework updateHomework(int id, Homework homework);
    void deleteHomework(int id);
}
