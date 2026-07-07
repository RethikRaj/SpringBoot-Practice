package in.rethikraj.SpringBootCRUDdemo.service;

import in.rethikraj.SpringBootCRUDdemo.entity.Student;
import in.rethikraj.SpringBootCRUDdemo.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class StudentService {
    private final StudentRepository studentRepository;

    @Autowired
    public StudentService(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    public Student createStudent(Student student) {
        // student with email id already exists => unique constraint on DB will handle it .
        // Business logic
        try {
            student.setDeleted(false);
            return studentRepository.save(student);
        }catch(Exception e) {
            System.out.println(e);
            return null;
        }
    }

    public Optional<Student> getStudentById(Long id) {
        return studentRepository.findByIdAndIsDeletedFalse(id);
    }

    public List<Student> getAllStudents() {
        return studentRepository.findByIsDeletedFalse();
    }

    public Student updateStudent(Long id, Student studentReq) {
        Optional<Student> existingStudent = studentRepository.findByIdAndIsDeletedFalse(id);

        if(existingStudent.isEmpty()) return null;

        // Way1 : ( Dangerous )
        // 1. If id is null → JPA thinks it's a new entity → INSERT, not update
        // 2. If the client does send an id in the body and it doesn't match the path id, you could accidentally overwrite the wrong row.
//        return studentRepository.save(studentReq);

        // Way 2 :
        Student studentToSave = existingStudent.get();
        studentToSave.setEmail(studentReq.getEmail());
        studentToSave.setSubject(studentReq.getSubject());
        studentToSave.setName(studentReq.getName());
        studentToSave.setAge(studentReq.getAge());
        studentToSave.setDepartment(studentReq.getDepartment());
        studentToSave.setDeleted(false);

        return studentRepository.save(studentToSave);

    }

    public boolean deleteStudent(Long id) {
        boolean isStudent = studentRepository.existsById(id);

        if(!isStudent) return false;

        studentRepository.deleteById(id);

        return true;
    }

    public boolean softDeleteStudent(Long id) {
        Optional<Student> existingStudent = studentRepository.findByIdAndIsDeletedFalse(id);

        if(existingStudent.isEmpty()) return false;

        Student studentToSave = existingStudent.get();
        studentToSave.setDeleted(true);
        studentRepository.save(studentToSave);
        return true;
    }
}
