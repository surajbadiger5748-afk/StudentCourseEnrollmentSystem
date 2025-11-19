package org.suraj.service;

import org.suraj.dao.StudentDAO;
import org.suraj.dao.StudentDAOImpl;
import org.suraj.entity.Course;
import org.suraj.entity.Student;

public class StudentServiceImpl implements StudentService {

    private final StudentDAO studentDAO = new StudentDAOImpl();

    public void addStudent(Student student) {
        studentDAO.save(student);
    }

    public Student getStudent(Long id) {
        return studentDAO.getById(id);
    }

    public void enrollInCourse(Student student, Course course) {
        student.getCourses().add(course);
        course.getStudents().add(student);
        studentDAO.update(student);
    }

    public void updateStudent(Student student) {
        studentDAO.update(student);
    }

    public void deleteStudent(Long id) {
        studentDAO.delete(id);
    }
}
