package com.techelevator.service;

import com.techelevator.dao.CurriculumDao;
import com.techelevator.dao.HomeworkDao;
import com.techelevator.dao.UserDao;
import com.techelevator.exception.DaoException;
import com.techelevator.exception.ServiceException;
import com.techelevator.model.Curriculum;
import com.techelevator.model.Homework;
import com.techelevator.model.User;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class HomeworkServiceImpl implements HomeworkService {

    private final HomeworkDao homeworkDao;
    private final UserDao userDao;

    public HomeworkServiceImpl(HomeworkDao homeworkDao, UserDao userDao) {
        this.homeworkDao = homeworkDao;
        this.userDao = userDao;
    }


    @Override
    //@Transactional(readOnly = true) //Make readOnly- performant for select queries during the transaction.
    public List<Homework> getAllHomework() {
        return homeworkDao.getHomework();
    }


    @Override
    //@Transactional(readOnly = true) //Make readOnly- performant for select queries during the transaction.
    public Homework getHomeworkById(int id, String userName) {
        User user = userDao.getUserByUsername(userName);


        Homework homework = homeworkDao.getHomeworkById(id);
        if (homework == null) {
            throw ServiceException.notFound("Homework not found: id= " + id);
        }
        if (user.getRole().equals("ADMIN") || homework.getSubmittedBy() == user.getId()) {
            return homework;
        }

        throw ServiceException.forbidden("You cannot view this homework.");
    }

    @Override
    //@Transactional(readOnly = true) //Make readOnly- performant for select queries during the transaction.
    public Homework createHomework(Homework homework) {
        try {
            return homeworkDao.createHomework(homework);
        } catch (DaoException e) {
            //Map Dao-level details to an API-level error
            throw ServiceException.badRequest("Unable to create homework: " + e.getMessage());
        }
    }

    @Override
    //@Transactional(readOnly = true) //Make readOnly- performant for select queries during the transaction.
    public Homework updateHomework(int id, Homework homework) {
        homework.setHomeworkId(id);
        try {
            Homework updatedHomework = homeworkDao.updateHomework(homework);
            if(updatedHomework == null) {
                throw ServiceException.notFound("Homework not found: id= " + id);
            }
            return updatedHomework;
        } catch (DaoException e) {
            //If your Dao throws on FK/unique constraint, you might map to 409
            throw ServiceException.conflict("Unable to update homework: " + e.getMessage());
        }
    }

    @Override
    //@Transactional(readOnly = true) //Make readOnly- performant for select queries during the transaction.
    public void deleteHomework(int id) {
        try {
            homeworkDao.deleteHomework(id);
        } catch (DaoException e) {
            // Decide if it’s 404 (not found) or 409 (FK constraint)
            String msg = e.getMessage() != null ? e.getMessage().toLowerCase() : "";
            if (msg.contains("not found")) {
                throw ServiceException.notFound("Homework not found: id=" + id);
            }
            throw ServiceException.conflict("Unable to delete homework (in use?): id=" + id);
        }
    }

}
