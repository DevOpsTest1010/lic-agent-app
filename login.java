import java.util.HashMap;
import java.util.Scanner;

class User {
    String username;

    User(String username) {
        this.username = username;
    }

    public String toString() {
        return "User: " + username;
    }
}

public class UserManager {
    static HashMap<String, User> users = new HashMap<>();
    static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        while (true) {
            System.out.println("\n1. Create User");
            System.out.println("2. Update User");
            System.out.println("3. Delete User");
            System.out.println("4. List Users");
            System.out.println("5. Exit");
            System.out.print("Choose an option: ");
            int choice = scanner.nextInt();
            scanner.nextLine(); // consume newline

            switch (choice) {
                case 1 -> createUser();
                case 2 -> updateUser();
                case 3 -> deleteUser();
                case 4 -> listUsers();
                case 5 -> {
                    System.out.println("Exiting...");
                    return;
                }
                default -> System.out.println("Invalid choice.");
            }
        }
    }

    static void createUser() {
        System.out.print("Enter username to create: ");
        String username = scanner.nextLine();
        if (users.containsKey(username)) {
            System.out.println("User already exists.");
        } else {
            users.put(username, new User(username));
            System.out.println("User created.");
        }
    }

    static void updateUser() {
        System.out.print("Enter current username: ");
        String oldUsername = scanner.nextLine();
        if (users.containsKey(oldUsername)) {
            System.out.print("Enter new username: ");
            String newUsername = scanner.nextLine();
            User user = users.remove(oldUsername);
            user.username = newUsername;
            users.put(newUsername, user);
            System.out.println("User updated.");
        } else {
            System.out.println("User not found.");
        }
    }

    static void deleteUser() {
        System.out.print("Enter username to delete: ");
        String username = scanner.nextLine();
        if (users.remove(username) != null) {
            System.out.println("User deleted.");
        } else {
            System.out.println("User not found.");
        }
    }

    static void listUsers() {
        if (users.isEmpty()) {
            System.out.println("No users found.");
        } else {
            users.values().forEach(System.out::println);
        }
    }
}