package org.suraj.service;

import org.suraj.dao.CourseDAOImpl;
import org.suraj.dao.CourseDAO;
import org.suraj.entity.Course;

public class CourseServiceImpl implements CourseService {

    private final CourseDAO courseDAO = new CourseDAOImpl();

    public void addCourse(Course course) {
        courseDAO.save(course);
    }

    public Course getCourse(Long id) {
        return courseDAO.getById(id);
    }

    public void updateCourse(Course course) {
        courseDAO.update(course);
    }

    public void deleteCourse(Long id) {
        courseDAO.delete(id);
    }
}
