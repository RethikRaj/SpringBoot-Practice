package in.rethikraj.SpringBootCRUDdemo.controller;

import in.rethikraj.SpringBootCRUDdemo.dto.*;
import in.rethikraj.SpringBootCRUDdemo.entity.Student;
import in.rethikraj.SpringBootCRUDdemo.service.StudentService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/v1/students")
public class StudentController {
    private final StudentService studentService;

    public StudentController(StudentService studentService) {
        this.studentService = studentService;
    }

    @PostMapping
    public ResponseEntity<CreateStudentResponsedto> createStudent(@RequestBody CreateStudentRequestdto studentRequestdto) {
        CreateStudentResponsedto studentResp =  studentService.createStudent(studentRequestdto);

        if(studentResp == null) return ResponseEntity.status(HttpStatus.CONFLICT).body(null);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(studentResp);
    }

    // Get One student by id
    @GetMapping("/{id}")
    public ResponseEntity<GetStudentResponsedto> getStudent(@PathVariable Long id) {
        GetStudentResponsedto studentResp = studentService.getStudentById(id);

        if(studentResp == null) return ResponseEntity.notFound().build();

        return ResponseEntity.ok(studentResp);
    }

    // Get all students
    @GetMapping
    public ResponseEntity<List<GetStudentResponsedto>> getAllStudents() {
        List<GetStudentResponsedto> students = studentService.getAllStudents();

        if(students.isEmpty()) return ResponseEntity.notFound().build();

        return ResponseEntity.ok(students);
    }

    // Update student
    @PutMapping("/{id}")
    public ResponseEntity<UpdateStudentResponsedto> updateStudent(@PathVariable Long id, @RequestBody UpdateStudentRequestdto studentRequestdto) {
        UpdateStudentResponsedto updatedStudent = studentService.updateStudent(id, studentRequestdto);

        if(updatedStudent == null) return ResponseEntity.notFound().build();

        return ResponseEntity.ok(updatedStudent);
    }

    // Delete student ( hard-delete )
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteStudent(@PathVariable Long id) {
        boolean isDeleted = studentService.deleteStudent(id);

        if(!isDeleted) return ResponseEntity.notFound().build();

        return ResponseEntity.ok("Record Deleted");
    }

    // Soft-delete Student
    @PatchMapping("/{id}/soft-delete")
    public ResponseEntity<String> softDeleteStudent(@PathVariable Long id) {
        boolean isDeleted = studentService.softDeleteStudent(id);

        if(!isDeleted) return ResponseEntity.notFound().build();

        return ResponseEntity.ok("Record Deleted");
    }

}
