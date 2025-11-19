package org.suraj.dao;

import org.suraj.entity.Student;
import java.util.List;

public interface StudentDAO {
    void save(Student student);
    Student getById(Long id);
    List<Student> getAll();
    void update(Student student);
    void delete(Long id);
}
