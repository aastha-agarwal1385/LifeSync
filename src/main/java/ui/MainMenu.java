package ui;

import model.User;
import service.UserService;
import utils.SessionManager;
import java.util.Scanner;

public class MainMenu {

    Scanner scanner = new Scanner(System.in);

    UserService userService = new UserService();

    public void start() {

        while (true) {

            System.out.println("\n===== LifeSync =====");

            System.out.println("1. Register");
            System.out.println("2. Login");
            System.out.println("3. Exit");

            System.out.print("Choose Option: ");

            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {

                case 1:
                    register();
                    break;

                case 2:
                    login();
                    break;

                case 3:
                    System.out.println("Exiting Application...");
                    return;

                default:
                    System.out.println("Invalid Choice!");
            }
        }
    }

    private void register() {

        System.out.print("Enter Username: ");
        String username = scanner.nextLine();

        System.out.print("Enter Email: ");
        String email = scanner.nextLine();

        System.out.print("Enter Password: ");
        String password = scanner.nextLine();

        User user = new User(username, email, password);

        userService.registerUser(user);
    }

    private void login() {

        System.out.print("Enter username: ");
        String username = scanner.nextLine();

        System.out.print("Enter Password: ");
        String password = scanner.nextLine();

        boolean success = userService.loginUser(username, password);

        if (success) {
            SessionManager.setCurrentUsername(username);

            System.out.println("Login Successful!");
            System.out.println("Welcome, " +
                    SessionManager.getCurrentUsername());
        } else {
            System.out.println("Invalid username or Password!");
        }
    }
}
