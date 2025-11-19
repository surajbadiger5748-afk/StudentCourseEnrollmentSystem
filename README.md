# 📘 Student Course Enrollment System

*A Java + Hibernate project built with a clean layered architecture*

---

## 🚀 About the Project

This is a **Student Course Enrollment System** developed using **Java, Hibernate ORM, and MySQL**.
I built this project to strengthen my backend fundamentals, understand ORM concepts deeply, and get hands-on experience with real-world **layered application architecture**.

The project follows an industry-standard structure:
**Controller → Service → DAO → Database**

---

## 🏗️ Tech Stack

* **Java 17**
* **Hibernate ORM**
* **MySQL Database**
* **Maven**
* **Layered Architecture (Controller → Service → DAO)**

---

## ✨ Features

### 👨‍🎓 Student Management

* Add new students
* Update student details
* Delete students
* View all students

### 📚 Course Management

* Add new courses
* Update course details
* Delete courses
* View all courses

### 🔗 Enrollment Management

* Enroll students into courses
* View enrolled courses of any student
* Uses **Many-to-Many ORM mapping** between Student ↔ Course

### 🖥️ Console Menu (Interactive UI)

* Simple, clean menu-driven console
* Choose required operations
* Smooth CLI experience

---

## 🗂️ Project Structure

```
src/
 ├── entity/
 │    ├── Student.java
 │    ├── Course.java
 │    └── Enrollment.java
 │
 ├── dao/
 │    ├── StudentDao.java
 │    ├── CourseDao.java
 │    └── EnrollmentDao.java
 │
 ├── service/
 │    ├── StudentService.java
 │    ├── CourseService.java
 │    └── EnrollmentService.java
 │
 ├── config/
 │    ├── HibernateUtil.java
 │    └── hibernate.cfg.xml
 │
 └── MainApp.java
```

---

## 🔧 Hibernate ORM Mapping

### Many-to-Many (Student ↔ Course)

* One student can enroll in many courses
* One course can have many students
* Mapped using a join table handled by Hibernate

---

## 📦 How to Run the Project

### 1️⃣ Clone the repository

```
git clone https://github.com/surajbadiger5748-afk/StudentCourseEnrollmentSystem.git
```

### 2️⃣ Configure MySQL

Create a database:

```
CREATE DATABASE student_course_db;
```

### 3️⃣ Update database credentials

In `hibernate.cfg.xml`

```
<property name="hibernate.connection.username">your-username</property>
<property name="hibernate.connection.password">your-password</property>
```

### 4️⃣ Build & Run

Open the project → run `MainApp.java`

The menu will appear with all options.

---

## 📈 Why I Built This

To strengthen my backend fundamentals and understand how real applications manage:

* Data persistence using ORM
* Multi-layered architecture
* Relationship mapping
* Real DB operations using Hibernate

This project helped me level up my backend engineering skills and build confidence working on larger Java applications.

---

## 🔗 GitHub Repository

[https://github.com/surajbadiger5748-afk/StudentCourseEnrollmentSystem](https://github.com/surajbadiger5748-afk/StudentCourseEnrollmentSystem)

---

## 🧑‍💻 Author

**Suraj Anil Badiger**
Java Backend Developer | Learning in Public | Building real projects

