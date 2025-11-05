package springhibernatestudentcrud.src.main.java.com.example.dao;

import springhibernatestudentcrud.src.main.java.com.example.model.Student;
import java.util.List;

public interface StudentDao {
Long save(Student student);
Student findById(Long id);
List<Student> findAll();
void update(Student student);
void delete(Long id);
}