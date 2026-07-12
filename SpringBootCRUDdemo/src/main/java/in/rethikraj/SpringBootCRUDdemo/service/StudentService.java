package in.rethikraj.SpringBootCRUDdemo.service;

import in.rethikraj.SpringBootCRUDdemo.dto.*;
import in.rethikraj.SpringBootCRUDdemo.entity.Student;
import in.rethikraj.SpringBootCRUDdemo.exception.DuplicateResourceException;
import in.rethikraj.SpringBootCRUDdemo.exception.ResourceNotFoundException;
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
        boolean isStudentExists = studentRepository.existsByEmailAndIsDeletedFalse(studentRequestdto.getEmail());

        if(isStudentExists) throw new DuplicateResourceException("Student with email already exists");

        Student student = mapToStudentEntity(studentRequestdto);
        Student createdStudent = studentRepository.save(student);

        return mapToStudentResponseDto(createdStudent);
    }

    public GetStudentResponsedto getStudentById(Long id) {
        Student existingStudent = studentRepository
                .findByIdAndIsDeletedFalse(id)
                .orElseThrow(() -> new ResourceNotFoundException("Student with the requested id does not exists"));

        return mapToGetStudentResponseDto(existingStudent);
    }

    public List<GetStudentResponsedto> getAllStudents() {
        List<Student> existingStudents = studentRepository.findByIsDeletedFalse();
        return existingStudents.stream()
                .map((student) -> mapToGetStudentResponseDto((student)))
                .toList();
    }

    public UpdateStudentResponsedto updateStudent(Long id, UpdateStudentRequestdto studentRequestdto) {
        Student existingStudent =
                studentRepository
                        .findByIdAndIsDeletedFalse(id)
                        .orElseThrow(() -> new ResourceNotFoundException("Student with the requested id does not exists"));


        Student studentToSave = mapToStudentEntity(existingStudent, studentRequestdto);

        Student updatedStudent = studentRepository.save(studentToSave);

        return mapToUpdateStudentResponseDto(updatedStudent);
    }

    public void deleteStudent(Long id) {
        Student existingStudent = studentRepository
                .findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Student with the requested id does not exists"));

        studentRepository.delete(existingStudent);
    }

    public void softDeleteStudent(Long id) {
        Student existingStudent = studentRepository
                .findByIdAndIsDeletedFalse(id)
                .orElseThrow(() -> new ResourceNotFoundException("Student with the requested id does not exists"));


        existingStudent.setDeleted(true);
        studentRepository.save(existingStudent);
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
