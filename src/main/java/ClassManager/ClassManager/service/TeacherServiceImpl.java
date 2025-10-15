
package ClassManager.ClassManager.service;

import ClassManager.ClassManager.model.TeacherModel;
import ClassManager.ClassManager.repository.TeacherRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class TeacherServiceImpl implements TeacherService {
    private final TeacherRepository repository;

    public TeacherServiceImpl(TeacherRepository repository) {
        this.repository = repository;
    }

    public List<TeacherModel> getAllTeachers() { return repository.findAll(); }
    public TeacherModel getTeacherById(Long id) { return repository.findById(id).orElse(null); }
    public TeacherModel createTeacher(TeacherModel teacher) { return repository.save(teacher); }
    public TeacherModel updateTeacher(Long id, TeacherModel teacher) {
        teacher.setId(id);
        return repository.save(teacher);
    }
    public void deleteTeacher(Long id) { repository.deleteById(id); }
}
