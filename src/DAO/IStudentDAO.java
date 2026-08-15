package DAO;

import Models.Student;

import java.util.List;

public interface IStudentDAO {
    void addStudent(Student student);
    void removeStudent(String rollNumber);
    Student getStudent(String rollNumber);
    List<Student> getAllStudents();
    String getLastRollNumber();
}
