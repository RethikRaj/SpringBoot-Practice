package in.rethikraj.repository;

import in.rethikraj.Config;
import in.rethikraj.model.Student;

import java.sql.*;

public class StudentRepository {

    public void createStudent(Student student) {
        String query = """
                        INSERT INTO students(name, email, age, password)
                        VALUES(?, ?, ?, ?)
                        """;

        try(
                Connection connection = DriverManager
                        .getConnection(Config.DB_URL, Config.DB_USERNAME, Config.DB_PASSWORD);
                PreparedStatement preparedStatement = connection.prepareStatement(query);
                ){

            // Set parameters values
            preparedStatement.setString(1, student.getName());
            preparedStatement.setString(2, student.getEmail());
            preparedStatement.setInt(3, student.getAge());
            preparedStatement.setString(4, student.getPassword());

            // Execute the query
            int rowsAffected = preparedStatement.executeUpdate();

            if(rowsAffected == 0) {
                System.out.println("Create Student failed");
            }else {
                System.out.println("Create Student successful");
            }

        }catch (SQLException e) {
            System.out.println(e.getMessage());
            e.printStackTrace();
        }
    }

    public void updateStudentByID(Student student, Long id) {
        String query = """
                     UPDATE students
                     SET name = ?,
                         email = ?,
                         age = ?
                     WHERE id = ?
                     """;

        try(
                Connection connection = DriverManager
                        .getConnection(Config.DB_URL, Config.DB_USERNAME, Config.DB_PASSWORD);
                PreparedStatement preparedStatement = connection.prepareStatement(query);
        ){

            // Set parameters values
            preparedStatement.setString(1, student.getName());
            preparedStatement.setString(2, student.getEmail());
            preparedStatement.setInt(3, student.getAge());
            preparedStatement.setLong(4, id);

            // Execute the query
            int rowsAffected = preparedStatement.executeUpdate();

            if(rowsAffected == 0) {
                System.out.println("Update Student failed");
            }else {
                System.out.println("Update Student successful");
            }

        }catch (SQLException e) {
            System.out.println(e.getMessage());
            e.printStackTrace();
        }
    }

    public void deleteStudentByID(Long id) {
        String query =  """
            DELETE from students WHERE id = ?
        """;

        try(
                Connection connection = DriverManager.getConnection(Config.DB_URL, Config.DB_USERNAME, Config.DB_PASSWORD);
                PreparedStatement preparedStatement = connection.prepareStatement(query);
                ) {
            preparedStatement.setLong(1, id);

            // Execute the query
            int rowsAffected = preparedStatement.executeUpdate();

            if(rowsAffected == 0) {
                System.out.println("Delete Student failed");
            }else {
                System.out.println("Delete Student successful");
            }
        }catch(SQLException e) {
            System.out.println(e.getMessage());
            e.printStackTrace();
        }
    }

    public void getAllStudents() {
        String query = """
                SELECT id, name, email, age, password FROM STUDENTS
                """;

        try(
                Connection connection = DriverManager.getConnection(Config.DB_URL, Config.DB_USERNAME, Config.DB_PASSWORD);
                PreparedStatement preparedStatement = connection.prepareStatement(query);
        ) {

            // Execute the query
            try(ResultSet resultSet = preparedStatement.executeQuery()) {
                while(resultSet.next()) {
                    Student student = mapRowToStudent(resultSet);
                    System.out.println(student);
                }
            }
        }catch(SQLException e) {
            System.out.println(e.getMessage());
            e.printStackTrace();
        }
    }

    public void getStudentByID(Long id) {
        String query = """
                SELECT id, name, email, age, password FROM STUDENTS WHERE id = ?
                """;

        try(
                Connection connection = DriverManager.getConnection(Config.DB_URL, Config.DB_USERNAME, Config.DB_PASSWORD);
                PreparedStatement preparedStatement = connection.prepareStatement(query);
        ) {
            preparedStatement.setLong(1, id);

            // Execute the query
            try(
                    ResultSet resultSet = preparedStatement.executeQuery();
                    ){
                if(resultSet.next()) {
                    Student student = mapRowToStudent(resultSet);
                    System.out.println(student);
                }
            }

        }catch(SQLException e) {
            System.out.println(e.getMessage());
            e.printStackTrace();
        }
    }

    private Student mapRowToStudent(ResultSet resultSet) throws SQLException {
        Student student = new Student();

        student.setId(resultSet.getLong("id"));
        student.setEmail(resultSet.getString("email"));
        student.setAge(resultSet.getInt("age"));
        student.setName(resultSet.getString("name"));
        student.setPassword(resultSet.getString("password"));

        return student;
    }
}
