package com.techelevator.service;

import com.techelevator.dao.CurriculumDao;
import com.techelevator.exception.DaoException;
import com.techelevator.exception.ServiceException;
import com.techelevator.model.Curriculum;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
//@Transactional  //Used to handle transactions within the class

public class CurriculumServiceImpl implements CurriculumService {

    private final CurriculumDao curriculumDao;

    public CurriculumServiceImpl(CurriculumDao curriculumDao) {
        this.curriculumDao = curriculumDao;
    }

    @Override
    //@Transactional(readOnly = true) //Make readOnly- performant for select queries during the transaction.
    public List<Curriculum> getAllCurriculum() {
        return curriculumDao.getAllCurriculum();
    }


    @Override
    //@Transactional(readOnly = true) //Make readOnly- performant for select queries during the transaction.
    public Curriculum getCurriculumById(int id) {
        Curriculum curriculum = curriculumDao.getCurriculumById(id);
        if(curriculum == null) {
            throw ServiceException.notFound("Curriculum not found: id= " + id);
        }
        return curriculum;
    }

    @Override
    //@Transactional(readOnly = true) //Make readOnly- performant for select queries during the transaction.
    public Curriculum createCurriculum(Curriculum curriculum) {
        try {
            return curriculumDao.createCurriculum(curriculum);
        } catch (DaoException e) {
            //Map Dao-level details to an API-level error
            throw ServiceException.badRequest("Unable to create curriculum: " + e.getMessage());
        }
    }

    @Override
    //@Transactional(readOnly = true) //Make readOnly- performant for select queries during the transaction.
    public Curriculum updateCurriculum(int id, Curriculum curriculum) {
        curriculum.setCurriculumId(id);
        try {
            Curriculum updatedCurriculum = curriculumDao.updateCurriculum(curriculum);
            if(updatedCurriculum == null) {
                throw ServiceException.notFound("Curriculum not found: id= " + id);

            }
            return updatedCurriculum;
        } catch (DaoException e) {
            //If your Dao throws on FK/unique constraint, you might map to 409
            throw ServiceException.conflict("Unable to update curriculum: " + e.getMessage());
        }
    }

    @Override
    //@Transactional(readOnly = true) //Make readOnly- performant for select queries during the transaction.
    public void deleteCurriculum(int id) {
        try {
            curriculumDao.deleteCurriculum(id);
        } catch (DaoException e) {
            // Decide if it’s 404 (not found) or 409 (FK constraint)
            String msg = e.getMessage() != null ? e.getMessage().toLowerCase() : "";
            if (msg.contains("not found")) {
                throw ServiceException.notFound("Curriculum not found: id=" + id);
            }
            throw ServiceException.conflict("Unable to delete curriculum (in use?): id=" + id);
        }
    }




}
