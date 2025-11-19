package org.suraj.service;

import org.suraj.entity.Course;
import org.suraj.entity.Student;

public interface StudentService {
    void addStudent(Student student);
    Student getStudent(Long id);
    void enrollInCourse(Student student, Course course);
    void updateStudent(Student student);
    void deleteStudent(Long id);
}
