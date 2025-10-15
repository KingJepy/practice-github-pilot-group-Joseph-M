package ClassManager.ClassManager.controller;

import ClassManager.ClassManager.model.TeacherModel;
import ClassManager.ClassManager.service.TeacherService;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/teachers")
public class TeacherController {
    private final TeacherService service;

    public TeacherController(TeacherService service) {
        this.service = service;
    }

    @GetMapping
    public List<TeacherModel> getAllTeachers() { return service.getAllTeachers(); }

    @GetMapping("/{id}")
    public TeacherModel getTeacherById(@PathVariable Long id) { return service.getTeacherById(id); }

    @PostMapping
    public TeacherModel createTeacher(@RequestBody TeacherModel teacher) { return service.createTeacher(teacher); }

    @PutMapping("/{id}")
    public TeacherModel updateTeacher(@PathVariable Long id, @RequestBody TeacherModel teacher) {
        return service.updateTeacher(id, teacher);
    }

    @DeleteMapping("/{id}")
    public void deleteTeacher(@PathVariable Long id) { service.deleteTeacher(id); }
}