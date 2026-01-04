package com.techelevator.service;

import com.techelevator.model.Curriculum;

import java.util.List;

public interface CurriculumService {
    List<Curriculum> getAllCurriculum();

    Curriculum getCurriculumById(int id);
    Curriculum createCurriculum(Curriculum curriculum);
    Curriculum updateCurriculum(int id, Curriculum curriculum);
    void deleteCurriculum(int id);
}
