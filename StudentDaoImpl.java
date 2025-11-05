package springhibernatestudentcrud.src.main.java.com.example.dao;

import springhibernatestudentcrud.src.main.java.com.example.model.Student;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;


import java.util.List;


@Repository
public class StudentDaoImpl implements StudentDao {


@Autowired
private SessionFactory sessionFactory;


private Session currentSession() {
return sessionFactory.getCurrentSession();
}


@Override
public Long save(Student student) {
return (Long) currentSession().save(student);
}


@Override
public Student findById(Long id) {
return currentSession().get(Student.class, id);
}


@Override
public List<Student> findAll() {
return currentSession().createQuery("from Student", Student.class).list();
}


@Override
public void update(Student student) {
currentSession().update(student);
}


@Override
public void delete(Long id) {
Student s = findById(id);
if (s != null) currentSession().delete(s);
}
}