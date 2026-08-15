package Models;

import Validation.StudentValidator;

public class Student {
    private String name;
    private String rollNumber;
    private int cls;
    private char section;
    private String emailId;
    private int age;
    private String phoneNumber;
    private String gender;

    public Student(
            String rollNumber,
            String name,
            int cls,
            char section,
            String emailId,
            int age,
            String phoneNumber,
            String gender) {

        StudentValidator.validateName(name);
        StudentValidator.validateEmail(emailId);
        StudentValidator.validateAge(age);
        StudentValidator.validatePhoneNumber(phoneNumber);

        this.rollNumber = rollNumber;
        this.name = name;
        this.cls = cls;
        this.section = section;
        this.emailId = emailId;
        this.age = age;
        this.phoneNumber = phoneNumber;
        this.gender = gender;
    }

    public void setRollNumber(String rollNumber) {
        this.rollNumber = rollNumber;
    }

    public String getName() {
        return name;
    }

    public String getRollNumber() {
        return rollNumber;
    }

    public int getCls() {
        return cls;
    }

    public char getSection() {
        return section;
    }

    public String getEmailId() {
        return emailId;
    }

    public int getAge() {
        return age;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public String getGender() {
        return gender;
    }

    @Override
    public String toString() {
        return "Student{" +
                "name='" + name + '\'' +
                ", rollNumber=" + rollNumber +
                ", cls=" + cls +
                ", section=" + section +
                ", emailId='" + emailId + '\'' +
                ", age=" + age +
                ", phoneNumber=" + phoneNumber +
                ", gender='" + gender + '\'' +
                '}';
    }
}