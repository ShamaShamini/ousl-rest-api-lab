
package lk.ousl.api;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/students")
public class StudentController {

    private final StudentRepository repository;

    public StudentController(StudentRepository repository) {
        this.repository = repository;
    }

    // GET all students
    @GetMapping
    public List<StudentDTO> getStudents() {

        return repository.findAll()
                .stream()
                .map(student -> new StudentDTO(
                        student.getId(),
                        student.getName(),
                        student.getCourse()
                ))
                .collect(Collectors.toList());
    }

    // POST a new student
    @PostMapping
    public StudentDTO addStudent(@RequestBody StudentDTO dto) {

        Student student = new Student(
                dto.getName(),
                dto.getCourse()
        );

        Student savedStudent = repository.save(student);

        return new StudentDTO(
                savedStudent.getId(),
                savedStudent.getName(),
                savedStudent.getCourse()
        );
    }
}
