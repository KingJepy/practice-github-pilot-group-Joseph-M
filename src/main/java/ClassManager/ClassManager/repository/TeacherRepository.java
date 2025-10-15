package ClassManager.ClassManager.repository;

import ClassManager.ClassManager.model.TeacherModel;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TeacherRepository extends JpaRepository<TeacherModel, Long> {}
