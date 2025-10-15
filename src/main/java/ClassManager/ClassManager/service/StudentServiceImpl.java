package ClassManager.ClassManager.service;

import ClassManager.ClassManager.model.StudentModel;
import ClassManager.ClassManager.repository.StudentRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class StudentServiceImpl implements StudentService {
    private final StudentRepository repository;

    public StudentServiceImpl(StudentRepository repository) {
        this.repository = repository;
    }

    public List<StudentModel> getAllStudents() { return repository.findAll(); }
    public StudentModel getStudentById(Long id) { return repository.findById(id).orElse(null); }
    public StudentModel createStudent(StudentModel student) { return repository.save(student); }
    public StudentModel updateStudent(Long id, StudentModel student) {
        student.setId(id);
        return repository.save(student);
    }
    public void deleteStudent(Long id) { repository.deleteById(id); }
}