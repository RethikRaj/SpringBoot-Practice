package in.rethikraj.SpringBootCRUDdemo.repository;


import in.rethikraj.SpringBootCRUDdemo.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface StudentRepository extends JpaRepository<Student, Long> {
    Optional<Student> findByIdAndIsDeletedFalse(Long id);
    List<Student> findByIsDeletedFalse();

    Boolean existsByEmailAndIsDeletedFalse(String email);
}
