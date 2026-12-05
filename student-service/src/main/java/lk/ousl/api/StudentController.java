package lk.ousl.api;

import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/students")
public class StudentController {

    private final StudentRepository repository;

    public StudentController(StudentRepository repository) {
        this.repository = repository;
    }

    // GET all students
    @GetMapping
    public List<Student> getStudents() {
        return repository.findAll();
    }

    // POST a new student
    @PostMapping
    public Student addStudent(@RequestBody Student student) {
        return repository.save(student);
    }
}