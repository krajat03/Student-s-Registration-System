package DAO;

import Database.DatabaseConnection;
import Models.Student;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class StudentDAOImpl implements IStudentDAO {
    @Override
    public void addStudent(Student student) {

        String sql = """
                INSERT INTO Students
                (name, rollNumber, class, section, email_Id, age, phoneNumber, gender)
                VALUES (?, ?, ?, ?, ?, ?, ?, ?)
                """;

        try (
                Connection connection = DatabaseConnection.getConnection();
                PreparedStatement ps = connection.prepareStatement(sql)
        ) {

            ps.setString(1, student.getName());
            ps.setString(2, student.getRollNumber());
            ps.setInt(3, student.getCls());
            ps.setString(4, String.valueOf(student.getSection()));
            ps.setString(5, student.getEmailId());
            ps.setInt(6, student.getAge());
            ps.setString(7, student.getPhoneNumber());
            ps.setString(8, student.getGender());

            // IMPORTANT
            ps.executeUpdate();

        } catch (SQLException e) {

            throw new RuntimeException(
                    "Failed to add student: " + e.getMessage()
            );
        }
    }

    @Override
    public void removeStudent(String rollNumber) {

        String sql = "DELETE FROM Students WHERE rollNumber = ?";

        try (
                Connection connection = DatabaseConnection.getConnection();
                PreparedStatement ps = connection.prepareStatement(sql)
        ) {

            ps.setString(1, rollNumber);

            int rows = ps.executeUpdate();

            if (rows == 0) {
                throw new RuntimeException(
                        "Student not found: " + rollNumber
                );
            }

        } catch (SQLException e) {

            throw new RuntimeException(
                    "Failed to remove student: " + e.getMessage()
            );
        }
    }


    @Override
    public Student getStudent(String rollNumber) {
        String sql = "SELECT * FROM Students WHERE rollNumber = ?";

        try (
                Connection connection = DatabaseConnection.getConnection();
                PreparedStatement ps = connection.prepareStatement(sql)
        ) {
            ps.setString(1, rollNumber);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                return new Student(
                        rs.getString("rollNumber"),
                        rs.getString("name"),
                        rs.getInt("class"),
                        rs.getString("section").charAt(0),
                        rs.getString("email_Id"),
                        rs.getInt("age"),
                        rs.getString("phoneNumber"),
                        rs.getString("gender")
                );
            } else
                return null;
        } catch (
                SQLException e) {

            throw new RuntimeException(
                    "Failed to fetch student: " + e.getMessage()
            );
        }
    }

    @Override
    public List<Student> getAllStudents() {

        List<Student> students = new ArrayList<>();

        String sql = "SELECT * FROM Students";

        try (
                Connection connection = DatabaseConnection.getConnection();
                PreparedStatement ps = connection.prepareStatement(sql);
                ResultSet rs = ps.executeQuery()
        ) {

            while (rs.next()) {

                Student student = new Student(
                        rs.getString("rollNumber"),
                        rs.getString("name"),
                        rs.getInt("class"),
                        rs.getString("section").charAt(0),
                        rs.getString("email_Id"),
                        rs.getInt("age"),
                        rs.getString("phoneNumber"),
                        rs.getString("gender")
                );

                students.add(student);
            }

        } catch (SQLException e) {

            throw new RuntimeException(
                    "Failed to fetch students: " + e.getMessage()
            );
        }

        return students;
    }

    @Override
    public String getLastRollNumber() {

        String sql = """
                SELECT rollNumber
                FROM Students
                ORDER BY CAST(SUBSTRING(rollNumber, 4) AS UNSIGNED) DESC
                LIMIT 1
                """;

        try (
                Connection connection = DatabaseConnection.getConnection();
                PreparedStatement ps = connection.prepareStatement(sql);
                ResultSet rs = ps.executeQuery()
        ) {

            if (rs.next()) {
                return rs.getString("rollNumber");
            }

            // No student exists in database
            return null;

        } catch (SQLException e) {

            throw new RuntimeException(
                    "Failed to get last roll number: " + e.getMessage()
            );
        }
    }

}
