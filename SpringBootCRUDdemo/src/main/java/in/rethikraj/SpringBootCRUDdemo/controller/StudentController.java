package in.rethikraj.SpringBootCRUDdemo.controller;

import in.rethikraj.SpringBootCRUDdemo.dto.*;
import in.rethikraj.SpringBootCRUDdemo.service.StudentService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/students")
public class StudentController {
    private final StudentService studentService;

    public StudentController(StudentService studentService) {
        this.studentService = studentService;
    }

    @PostMapping
    public ResponseEntity<CreateStudentResponsedto> createStudent(
            @Valid @RequestBody CreateStudentRequestdto studentRequestdto) {
        CreateStudentResponsedto studentResp =  studentService.createStudent(studentRequestdto);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(studentResp);
    }

    // Get One student by id
    @GetMapping("/{id}")
    public ResponseEntity<GetStudentResponsedto> getStudent(@PathVariable Long id) {
        GetStudentResponsedto studentResp = studentService.getStudentById(id);
        return ResponseEntity.ok(studentResp);
    }

    // Get all students
    @GetMapping
    public ResponseEntity<List<GetStudentResponsedto>> getAllStudents() {
        List<GetStudentResponsedto> students = studentService.getAllStudents();
        return ResponseEntity.ok(students);
    }

    // Update student
    @PutMapping("/{id}")
    public ResponseEntity<UpdateStudentResponsedto> updateStudent(@PathVariable Long id, @RequestBody UpdateStudentRequestdto studentRequestdto) {
        UpdateStudentResponsedto updatedStudent = studentService.updateStudent(id, studentRequestdto);
        return ResponseEntity.ok(updatedStudent);
    }

    // Delete student ( hard-delete )
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteStudent(@PathVariable Long id) {
        studentService.deleteStudent(id);

        return ResponseEntity.noContent().build();
    }

    // Soft-delete Student
    @PatchMapping("/{id}/soft-delete")
    public ResponseEntity<Void> softDeleteStudent(@PathVariable Long id) {
        studentService.softDeleteStudent(id);

        return ResponseEntity.noContent().build();
    }

}
