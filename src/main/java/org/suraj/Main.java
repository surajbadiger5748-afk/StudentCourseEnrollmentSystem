package org.suraj;

import org.hibernate.Session;
import org.hibernate.Transaction;
import org.suraj.entity.Course;
import org.suraj.entity.Student;
import org.suraj.util.HibernateUtil;

import java.util.HashSet;
import java.util.Scanner;
import java.util.Set;

public class Main {

    private static final Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        while (true) {
            System.out.println("\n=== Student-Course Enrollment System ===");
            System.out.println("1. Add Student & Courses");
            System.out.println("2. View All Students");
            System.out.println("3. Update Student");
            System.out.println("4. Delete Student");
            System.out.println("5. Exit");
            System.out.print("Choose an option: ");

            int choice = Integer.parseInt(scanner.nextLine());

            switch (choice) {
                case 1 -> createData();
                case 2 -> readData();
                case 3 -> updateData();
                case 4 -> deleteData();
                case 5 -> {
                    HibernateUtil.getSessionFactory().close();
                    System.out.println("Exiting...");
                    return;
                }
                default -> System.out.println("Invalid choice! Try again.");
            }
        }
    }

    private static void createData() {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();

        System.out.print("Enter student name: ");
        String name = scanner.nextLine();
        System.out.print("Enter student email: ");
        String email = scanner.nextLine();

        Student student = new Student();
        student.setName(name);
        student.setEmail(email);

        Set<Course> courses = new HashSet<>();
        while (true) {
            System.out.print("Enter course title (or 'done' to finish): ");
            String title = scanner.nextLine();
            if (title.equalsIgnoreCase("done")) break;

            System.out.print("Enter course description: ");
            String desc = scanner.nextLine();

            Course course = new Course();
            course.setTitle(title);
            course.setDescription(desc);

            courses.add(course);
            course.getStudents().add(student);
        }

        student.setCourses(courses);

        session.persist(student);
        tx.commit();
        session.close();

        System.out.println("Student & courses added successfully!");
    }

    private static void readData() {
        Session session = HibernateUtil.getSessionFactory().openSession();
        var students = session.createQuery("from Student", Student.class).list();

        for (Student s : students) {
            System.out.println("\nStudent: " + s.getName() + " | Email: " + s.getEmail());
            System.out.println("Enrolled Courses:");
            s.getCourses().forEach(c -> System.out.println(" - " + c.getTitle()));
        }
        session.close();
    }

    private static void updateData() {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();

        System.out.print("Enter student ID to update: ");
        long id = Long.parseLong(scanner.nextLine());

        Student student = session.get(Student.class, id);
        if (student == null) {
            System.out.println("Student not found!");
            session.close();
            return;
        }

        System.out.print("Enter new name (leave blank to skip): ");
        String newName = scanner.nextLine();
        if (!newName.isEmpty()) student.setName(newName);

        System.out.print("Do you want to add a course? (yes/no): ");
        String addCourse = scanner.nextLine();
        if (addCourse.equalsIgnoreCase("yes")) {
            System.out.print("Enter course title: ");
            String title = scanner.nextLine();
            System.out.print("Enter course description: ");
            String desc = scanner.nextLine();

            Course course = new Course();
            course.setTitle(title);
            course.setDescription(desc);

            student.getCourses().add(course);
            course.getStudents().add(student);
        }

        session.merge(student);
        tx.commit();
        session.close();

        System.out.println("Student updated successfully!");
    }

    private static void deleteData() {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();

        System.out.print("Enter student ID to delete: ");
        long id = Long.parseLong(scanner.nextLine());

        Student student = session.get(Student.class, id);
        if (student == null) {
            System.out.println("Student not found!");
            session.close();
            return;
        }

        session.remove(student);
        tx.commit();
        session.close();

        System.out.println("Student deleted successfully!");
    }
}
