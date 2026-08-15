package Service;

import Models.Student;

public interface IStudentService {
    void addStudent(Student student);
    void removeStudent(String id);
    void displayAllStudents();
    void studentDetail(String id);
    String generateRollNumber();
}
