package in.rethikraj.SpringBootCRUDdemo.dto;

import jakarta.validation.constraints.*;

public class CreateStudentRequestdto {
    @NotBlank(message = "Name cannot be blank or null or empty")
    @Size(min=5, max = 50, message = "Student name must be within 5 to 50 character long")
    private String name;

    @Email(message = "Student email must be valid")
    private String email;

    @Min(value = 18, message = "Student must be at least 18 years old")
    @NotNull(message = "age is required")
    private Integer age;

    @NotBlank(message = "Department cannot be blank or null or empty")
    private String department;

    @NotBlank(message = "Subject is required")
    private String subject;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public String getSubject() {
        return subject;
    }

    public void setSubject(String subject) {
        this.subject = subject;
    }
}
