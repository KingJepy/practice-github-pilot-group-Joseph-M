package ClassManager.ClassManager.service;

import ClassManager.ClassManager.model.TeacherModel;
import java.util.List;

public interface TeacherService {
    List<TeacherModel> getAllTeachers();
    TeacherModel getTeacherById(Long id);
    TeacherModel createTeacher(TeacherModel teacher);
    TeacherModel updateTeacher(Long id, TeacherModel teacher);
    void deleteTeacher(Long id);
}