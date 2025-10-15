package ClassManager.ClassManager.repository;

import ClassManager.ClassManager.model.StudentModel;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StudentRepository extends JpaRepository<StudentModel, Long> {}
