package org.suraj.dao;

import org.suraj.entity.Course;
import java.util.List;

public interface CourseDAO {
    void save(Course course);
    Course getById(Long id);
    List<Course> getAll();
    void update(Course course);
    void delete(Long id);
}
