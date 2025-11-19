package org.suraj.dao;

import org.suraj.entity.Course;
import org.suraj.util.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.Transaction;
import org.suraj.dao.CourseDAO;

import java.util.List;

public class CourseDAOImpl implements CourseDAO {

    public void save(Course course) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();
        session.persist(course);
        tx.commit();
        session.close();
    }

    public Course getById(Long id) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Course c = session.get(Course.class, id);
        session.close();
        return c;
    }

    public List<Course> getAll() {
        Session session = HibernateUtil.getSessionFactory().openSession();
        List<Course> list = session.createQuery("from Course", Course.class).list();
        session.close();
        return list;
    }

    public void update(Course course) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();
        session.merge(course);
        tx.commit();
        session.close();
    }

    public void delete(Long id) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();
        Course c = session.get(Course.class, id);
        if (c != null) session.remove(c);
        tx.commit();
        session.close();
    }
}
