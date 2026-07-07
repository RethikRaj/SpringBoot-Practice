package in.rethikraj.SpringBootCRUDdemo.controller;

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
    public ResponseEntity<Student> createStudent(@RequestBody Student student) {
        Student createdStudent =  studentService.createStudent(student);

        if(createdStudent == null) return ResponseEntity.status(HttpStatus.CONFLICT).body(null);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(createdStudent);
    }

    // Get One student by id
    @GetMapping("/{id}")
    public ResponseEntity<Student> getStudent(@PathVariable Long id) {
        Optional<Student> student = studentService.getStudentById(id);

        if(student.isEmpty()) return ResponseEntity.notFound().build();

        return ResponseEntity.ok(student.get());
    }

    // Get all students
    @GetMapping
    public ResponseEntity<List<Student>> getAllStudents() {
        List<Student> students = studentService.getAllStudents();

        if(students.isEmpty()) return ResponseEntity.notFound().build();

        return ResponseEntity.ok(students);
    }

    // Update student
    @PutMapping("/{id}")
    public ResponseEntity<Student> updateStudent(@PathVariable Long id, @RequestBody Student studentReq) {
        Student updatedStudent = studentService.updateStudent(id, studentReq);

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
