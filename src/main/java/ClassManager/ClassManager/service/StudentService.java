package ClassManager.ClassManager.service;

import ClassManager.ClassManager.model.StudentModel;
import java.util.List;

public interface StudentService {
    List<StudentModel> getAllStudents();
    StudentModel getStudentById(Long id);
    StudentModel createStudent(StudentModel teacher);
    StudentModel updateStudent(Long id, StudentModel teacher);
    void deleteStudent(Long id);
}
