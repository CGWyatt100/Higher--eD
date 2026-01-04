package com.techelevator.dao;

import com.techelevator.model.Curriculum;
import com.techelevator.model.Homework;

import java.util.List;

public interface CurriculumDao {

    List<Curriculum> getAllCurriculum();

    Curriculum getCurriculumById(int id);

    Curriculum createCurriculum(Curriculum curriculum);

    Curriculum updateCurriculum(Curriculum curriculum);

    int deleteCurriculum(int id);
}
