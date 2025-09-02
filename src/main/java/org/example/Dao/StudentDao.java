package org.example.Dao;

import jakarta.transaction.Transactional;
import org.example.entities.Student;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import java.util.List;

@Transactional
public class StudentDao {

    private SessionFactory sessionFactory;
    public static int insert() {
                return 0;
    }

    public void setSessionFactory(SessionFactory sessionFactory) {
        this.sessionFactory = sessionFactory;
    }

    public int insert(Student student) {
        Session session = this.sessionFactory.getCurrentSession();
        return (Integer) session.save(student);
    }

    // GET THE SINGLE OBJECT
    public Student getStudent(int studentId) {
        Session session = this.sessionFactory.getCurrentSession();
        return session.get(Student.class, studentId);
    }

    // GET ALL STUDENTS (ALL ROWS)
    public  List<Student> getAllStudents() {
        Session session = this.sessionFactory.getCurrentSession();
        return session.createQuery("from Student", Student.class).list();
    }
    // DELETE STUDENT
    public void delete(int studentId) {
        Session session = this.sessionFactory.getCurrentSession();
        Student student = session.get(Student.class, studentId);
        session.delete(student);
    }
    // UPDATING THE STUDENT
    public void update(Student student) {
        Session session = this.sessionFactory.getCurrentSession();
        session.update(student);
    }
}