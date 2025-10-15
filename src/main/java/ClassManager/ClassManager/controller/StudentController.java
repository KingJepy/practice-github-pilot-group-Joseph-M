package ClassManager.ClassManager.controller;

import ClassManager.ClassManager.model.StudentModel;
import ClassManager.ClassManager.service.StudentService;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/students")
public class StudentController {
    private final StudentService service;

    public StudentController(StudentService service) {
        this.service = service;
    }

    @GetMapping
    public List<StudentModel> getAllStudents() { return service.getAllStudents(); }

    @GetMapping("/{id}")
    public StudentModel getTeacherById(@PathVariable Long id) { return service.getStudentById(id); }

    @PostMapping
    public StudentModel createStudent(@RequestBody StudentModel student) { return service.createStudent(student); }

    @PutMapping("/{id}")
    public StudentModel updateTeacher(@PathVariable Long id, @RequestBody StudentModel student) {
        return service.updateStudent(id, student);
    }

    @DeleteMapping("/{id}")
    public void deleteTeacher(@PathVariable Long id) { service.deleteStudent(id); }
}
