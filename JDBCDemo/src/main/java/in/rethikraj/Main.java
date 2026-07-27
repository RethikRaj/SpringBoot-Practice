package in.rethikraj;


import in.rethikraj.model.Student;
import in.rethikraj.repository.StudentRepository;

public class Main {
    public static void main(String[] args) {
        System.out.println("Hello World");

        StudentRepository repository = new StudentRepository();

        // repository.createStudent(new Student("Captain America", 51, "steve@gmail.com", "13456789"));

        // repository.updateStudentByID(new Student("Rethik Raj", 22, "rethikraj@gmail.com", "1234567"), 1L);

//        repository.deleteStudentByID(2L);

        // repository.getAllStudents();

        repository.getStudentByID(3L);

    }
}