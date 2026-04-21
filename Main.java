
import java.util.Scanner;
import java.util.ArrayList;

class User {
    String name;
    String userId;
    String password;
    double balance;
    ArrayList<String> history;

    public User(String name, String userId, String password) {
        this.name = name;
        this.userId = userId;
        this.password = password;
        this.balance = 0.0;
        this.history = new ArrayList<>();
        this.history.add("Account created with 0 balance.");
    }
}

public class Main {
    static ArrayList<User> userList = new ArrayList<>();
    static Scanner sc = new Scanner(System.in);
    static User loggedInUser = null;

    public static void main(String[] args) {
        while (true) {
            System.out.println("\n--- Welcome to Digital Wallet ---");
            System.out.println("1. Register");
            System.out.println("2. Login");
            System.out.println("3. Exit");
            System.out.print("Choose an option: ");

            if (!sc.hasNextInt()) {
                sc.nextLine();
                continue;
            }

            int choice = sc.nextInt();
            sc.nextLine(); // Clear buffer

            if (choice == 1) {
                register();
            } else if (choice == 2) {
                login();
            } else if (choice == 3) {
                System.out.println("Thank you for using the app!");
                break;
            } else {
                System.out.println("Invalid choice!");
            }
        }
    }

    public static void register() {
        System.out.print("Enter your name: ");
        String name = sc.nextLine();
        System.out.print("Enter a User ID: ");
        String id = sc.nextLine();
        System.out.print("Enter a password: ");
        String pass = sc.nextLine();

        for (User u : userList) {
            if (u.userId.equals(id)) {
                System.out.println("User ID already taken! Try another.");
                return;
            }
        }

        User newUser = new User(name, id, pass);
        userList.add(newUser);
        System.out.println("Registration Successful!");
    }

    public static void login() {
        System.out.print("Enter User ID: ");
        String id = sc.nextLine();
        System.out.print("Enter Password: ");
        String pass = sc.nextLine();

        for (User u : userList) {
            if (u.userId.equals(id) && u.password.equals(pass)) {
                loggedInUser = u;
                System.out.println("Login Successful! Welcome " + u.name);
                userMenu();
                return;
            }
        }
        System.out.println("Wrong ID or Password!");
    }

    public static void userMenu() {
        while (loggedInUser != null) {
            System.out.println("\n--- Wallet Menu ---");
            System.out.println("1. Check Balance");
            System.out.println("2. Add Money");
            System.out.println("3. Send Money");
            System.out.println("4. Transaction History");
            System.out.println("5. Logout");
            System.out.print("Select an option: ");

            if (!sc.hasNextInt()) {
                sc.nextLine();
                continue;
            }

            int choice = sc.nextInt();
            sc.nextLine();

            if (choice == 1) {
                System.out.println("Current Balance: Rs. " + loggedInUser.balance);
            } else if (choice == 2) {
                System.out.print("Enter amount to add: ");
                double amount = sc.nextDouble();
                if (amount > 0) {
                    loggedInUser.balance += amount;
                    loggedInUser.history.add("Added: Rs. " + amount);
                    System.out.println("Money added successfully!");
                }
            } else if (choice == 3) {
                sendMoney();
            } else if (choice == 4) {
                System.out.println("-- Transaction History --");
                for (String record : loggedInUser.history) {
                    System.out.println(record);
                }
            } else if (choice == 5) {
                loggedInUser = null;
                System.out.println("Logged out.");
            }
        }
    }

    public static void sendMoney() {
        System.out.print("Enter Receiver User ID: ");
        String receiverId = sc.nextLine();
        System.out.print("Enter Amount to send: ");
        double amount = sc.nextDouble();

        if (amount > loggedInUser.balance) {
            System.out.println("Insufficient balance!");
            return;
        }

        for (User receiver : userList) {
            if (receiver.userId.equals(receiverId)) {
                loggedInUser.balance -= amount;
                receiver.balance += amount;
                loggedInUser.history.add("Sent Rs. " + amount + " to " + receiverId);
                receiver.history.add("Received Rs. " + amount + " from " + loggedInUser.userId);
                System.out.println("Transaction Successful!");
                return;
            }
        }
        System.out.println("Receiver ID not found!");
    }
}
