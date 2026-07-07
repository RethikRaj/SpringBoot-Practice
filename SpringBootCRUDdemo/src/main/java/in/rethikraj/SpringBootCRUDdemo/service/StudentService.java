package in.rethikraj.SpringBootCRUDdemo.service;

import in.rethikraj.SpringBootCRUDdemo.dto.*;
import in.rethikraj.SpringBootCRUDdemo.entity.Student;
import in.rethikraj.SpringBootCRUDdemo.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class StudentService {
    private final StudentRepository studentRepository;

    @Autowired
    public StudentService(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    public CreateStudentResponsedto createStudent(CreateStudentRequestdto studentRequestdto) {
        // student with email id already exists => unique constraint on DB will handle it .
        // Business logic
        try {
            Student student = mapToStudentEntity(studentRequestdto);
            Student createdStudent = studentRepository.save(student);

            return mapToStudentResponseDto(createdStudent);
        }catch(Exception e) {
            System.out.println(e);
            return null;
        }
    }

    public GetStudentResponsedto getStudentById(Long id) {
        Optional<Student> student = studentRepository.findByIdAndIsDeletedFalse(id);

        if(student.isEmpty()) return null;

        Student existingStudent = student.get();
        return mapToGetStudentResponseDto(existingStudent);
    }

    public List<GetStudentResponsedto> getAllStudents() {
        List<Student> students = studentRepository.findByIsDeletedFalse();
        return students.stream()
                .map((student) -> mapToGetStudentResponseDto((student)))
                .toList();
    }

    public UpdateStudentResponsedto updateStudent(Long id, UpdateStudentRequestdto studentRequestdto) {
        Optional<Student> existingStudent = studentRepository.findByIdAndIsDeletedFalse(id);

        if(existingStudent.isEmpty()) return null;

        // Way1 : ( Dangerous )
        // 1. If id is null → JPA thinks it's a new entity → INSERT, not update
        // 2. If the client does send an id in the body and it doesn't match the path id, you could accidentally overwrite the wrong row.
//        return studentRepository.save(studentReq);

        // Way 2 :
        Student studentToSave = mapToStudentEntity(existingStudent.get(), studentRequestdto);

        Student updatedStudent = studentRepository.save(studentToSave);

        return mapToUpdateStudentResponseDto(updatedStudent);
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


    // Mappers
    private Student mapToStudentEntity(CreateStudentRequestdto studentRequestdto) {
        Student student = new Student();
        student.setName(studentRequestdto.getName());
        student.setEmail(studentRequestdto.getEmail());
        student.setAge(studentRequestdto.getAge());
        student.setDepartment(studentRequestdto.getDepartment());
        student.setSubject(studentRequestdto.getSubject());

        student.setDeleted(false);
        student.setCreatedAt(LocalDateTime.now());
        student.setUpdatedAt(LocalDateTime.now());
        return student;
    }

    private CreateStudentResponsedto mapToStudentResponseDto(Student student) {
        CreateStudentResponsedto responseDto = new CreateStudentResponsedto();

        // Later to builder design pattern(aftern learning it)
        responseDto.setId(student.getId());
        responseDto.setName(student.getName());
        responseDto.setEmail(student.getEmail());
        responseDto.setAge(student.getAge());
        responseDto.setDepartment(student.getDepartment());
        responseDto.setSubject(student.getSubject());
        responseDto.setCreatedAt(student.getCreatedAt());
        responseDto.setUpdatedAt(student.getUpdatedAt());
        return responseDto;
    }

    private GetStudentResponsedto mapToGetStudentResponseDto(Student student) {
        GetStudentResponsedto responseDto = new GetStudentResponsedto();

        responseDto.setId(student.getId());
        responseDto.setName(student.getName());
        responseDto.setEmail(student.getEmail());
        responseDto.setAge(student.getAge());
        responseDto.setDepartment(student.getDepartment());
        responseDto.setSubject(student.getSubject());
        responseDto.setCreatedAt(student.getCreatedAt());
        return responseDto;
    }

    private Student mapToStudentEntity(Student existingStudent, UpdateStudentRequestdto studentRequestdto) {
        existingStudent.setName(studentRequestdto.getName());
        existingStudent.setAge(studentRequestdto.getAge());
        existingStudent.setDepartment(studentRequestdto.getDepartment());
        existingStudent.setSubject(studentRequestdto.getSubject());
        existingStudent.setUpdatedAt(LocalDateTime.now());
        existingStudent.setDeleted(false);
        return existingStudent;
    }

    private UpdateStudentResponsedto mapToUpdateStudentResponseDto(Student student) {
        UpdateStudentResponsedto responseDto = new UpdateStudentResponsedto();

        responseDto.setName(student.getName());
        responseDto.setAge(student.getAge());
        responseDto.setDepartment(student.getDepartment());
        responseDto.setSubject(student.getSubject());
        responseDto.setUpdatedAt(student.getUpdatedAt());
        return responseDto;
    }
}
