package springhibernatestudentcrud.src.main.java.com.example;

import springhibernatestudentcrud.src.main.java.com.example.config.AppConfig;
import springhibernatestudentcrud.src.main.java.com.example.model.Student;
import springhibernatestudentcrud.src.main.java.com.example.service.StudentService;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import java.util.List;

public class MainApp {
    public static void main(String[] args) {
        // Load Spring configuration (Java-based)
        AnnotationConfigApplicationContext ctx = new AnnotationConfigApplicationContext(AppConfig.class);

        // Get the service bean from Spring context (Dependency Injection)
        StudentService service = ctx.getBean(StudentService.class);

        System.out.println("---- CREATE ----");
        Student s1 = new Student("Alice", 20, "CSE");
        Student s2 = new Student("Bob", 22, "ECE");

        Long id1 = service.create(s1);
        Long id2 = service.create(s2);
        System.out.println("Saved IDs: " + id1 + ", " + id2);

        System.out.println("---- READ ALL ----");
        List<Student> all = service.getAll();
        all.forEach(System.out::println);

        System.out.println("---- UPDATE ----");
        Student toUpdate = service.getById(id1);
        toUpdate.setMajor("IT");
        toUpdate.setAge(21);
        service.update(toUpdate);
        System.out.println("After update: " + service.getById(id1));

        System.out.println("---- TRANSACTION (Rollback Demo) ----");
        try {
            Student tx1 = new Student("TxStudent1", 19, "Math");
            Student tx2 = new Student("TxStudent2", 20, "Physics");
            // This will throw an exception and rollback both inserts
            service.createTwoAndFail(tx1, tx2);
        } catch (Exception e) {
            System.out.println("Caught exception: " + e.getMessage());
        }

        System.out.println("After failed transaction, current students:");
        service.getAll().forEach(System.out::println);

        System.out.println("---- DELETE ----");
        service.delete(id2);
        service.getAll().forEach(System.out::println);

        ctx.close();
    }
}