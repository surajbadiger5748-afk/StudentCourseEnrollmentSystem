package org.suraj.service;

import org.suraj.entity.Course;

public interface CourseService {
    void addCourse(Course course);
    Course getCourse(Long id);
    void updateCourse(Course course);
    void deleteCourse(Long id);
}
