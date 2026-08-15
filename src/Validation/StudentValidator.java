package Validation;

import Exceptions.*;

public class StudentValidator {
    //    Age
    public static void validateAge(int age) {
        if (age < 16 || age > 60) {
            throw new InvalidAgeException("Invalid age " + age);
        }
    }

    //    Email
    public static void validateEmail(String email) {
        if (!email.matches("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$")) {
            throw new InvalidEmailException("Invalid email address");
        }
    }

    //    Name
    public static void validateName(String name) {
        if (name == null || name.trim().isEmpty()) {
            throw new InvalidNameException(
                    "Name cannot be empty!"
            );
        }

        for (char c : name.toCharArray()) {

            if (Character.isDigit(c)) {
                throw new InvalidNameException(
                        "Name cannot contain any digit"
                );
            }
        }
    }

//    Phone Number
    public static void validatePhoneNumber(String phoneNumber) {
        if (phoneNumber.length() != 10) {
            throw new InvalidPhoneNumberException("Phone number must contain exactly 10 digits!");
        }
    }

}
