package Service;

import DAO.IStudentDAO;
import DAO.StudentDAOImpl;
import Exceptions.StudentNotFoundException;
import Models.Student;

import java.util.List;

public class StudentServiceImpl implements IStudentService {
    private final IStudentDAO studentDAO = new StudentDAOImpl();

    @Override
    public void addStudent(Student student) {
        String lastRollNumber = studentDAO.getLastRollNumber();

        int nextRollNumber;

        if (lastRollNumber == null) {
            nextRollNumber = 1001;
        } else {
            int lastNumber = Integer.parseInt(
                    lastRollNumber.substring(3)
            );

            nextRollNumber = lastNumber + 1;
        }
        student.setRollNumber("STU" + nextRollNumber);
        studentDAO.addStudent(student);
    }

    @Override
    public void removeStudent(String id) {
        String key = id.toUpperCase().trim();
        Student student = studentDAO.getStudent(key);

        if (student == null) {
            throw new StudentNotFoundException(
                    "Student not found: " + id
            );
        }

        studentDAO.removeStudent(key);
        System.out.println("Student removed successfully.");
    }

    @Override
    public void displayAllStudents() {
        List<Student> students = studentDAO.getAllStudents();
        if (students.isEmpty()) {
            System.out.println("No students registered!");
            return;
        }

        for (Student student : students) {
            System.out.println(student);
        }
    }

    @Override
    public void studentDetail(String id) {
        String key = id.toLowerCase().trim();

        Student student = studentDAO.getStudent(key);

        if (student == null) {
            throw new StudentNotFoundException(
                    "Student not found: " + id
            );
        }

        System.out.println(student);
    }

    @Override
    public String generateRollNumber() {
        String lastRollNum = studentDAO.getLastRollNumber();
        if (lastRollNum == null) {
            return "STU001";
        }

        int lastNumber = Integer.parseInt(
                lastRollNum.substring(3)
        );

        int nextNumber = lastNumber + 1;

        return String.format("STU%03d", nextNumber);
    }
}
