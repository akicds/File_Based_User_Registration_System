import exceptions.RegistrationException;
import model.User;
import service.UserFileReader;

import java.util.List;

public class Main {
    public static void main(String[] args) {

        UserFileReader reader = new UserFileReader();

        try {
            List<User> users = reader.readUsers("users.txt");

            System.out.println("\nValid users:");
            for (User user : users) {
                System.out.println(user);
            }

        } catch (RegistrationException e) {
            System.out.println("Registration failed: " + e.getMessage());
        }

        System.out.println("\nProgram finished safely.");
    }
}