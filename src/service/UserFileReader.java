package service;

import exceptions.FileProcessingException;
import exceptions.InvalidUserDataException;
import exceptions.RegistrationException;
import model.User;

import java.io.*;
import java.util.*;

public class UserFileReader {

    public List<User> readUsers(String filePath) throws RegistrationException {
        List<User> users = new ArrayList<>();

        //try-with-resources
        try (BufferedReader reader = new BufferedReader(new FileReader(filePath))) {
            String line;
            int lineNumber = 0;

            while ((line = reader.readLine()) != null) {
                lineNumber++;
                try {
                    users.add(parseUser(line));
                } catch (InvalidUserDataException e) {
                    System.out.println("Line " + lineNumber + " skipped: " + e.getMessage());
                }
            }
        } catch (IOException e) {
            throw new FileProcessingException("Failed to read file: " + e.getMessage());
        }

        return users;
    }

    private boolean isValidEmail(String email) {
        String emailRegex = "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$";
        return email.matches(emailRegex);
    }

    private User parseUser(String line) throws InvalidUserDataException {
        String[] parts = line.split(",");

        if (parts.length != 3) {
            throw new InvalidUserDataException("Incorrect number of fields");
        }

        int id;
        int age;
        String email = parts[1].trim();

        try {
            id = Integer.parseInt(parts[0].trim());
        } catch (NumberFormatException e) {
            throw new InvalidUserDataException("Invalid ID");
        }

        if (email.isEmpty() || !isValidEmail(email)) {
            throw new InvalidUserDataException("Invalid email format");
        }

        try {
            age = Integer.parseInt(parts[2].trim());
        } catch (NumberFormatException e) {
            throw new InvalidUserDataException("Age is not a number");
        }

        if (age < 0) {
            throw new InvalidUserDataException("Age cannot be negative");
        }

        if (age < 18) {
            throw new InvalidUserDataException("User must be at least 18 years old");
        }

        return new User(id, email, age);
    }
}