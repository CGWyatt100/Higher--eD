package com.techelevator.dao;

import com.techelevator.model.Homework;

import java.util.List;

public interface HomeworkDao {
    List<Homework> getHomework();

    Homework getHomeworkById(int id);

    Homework createHomework(Homework homework);

    Homework updateHomework(Homework homework);

    int deleteHomework(int id);
}
