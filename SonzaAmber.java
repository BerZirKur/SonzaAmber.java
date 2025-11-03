		import java.util.Scanner;

public class SonzaAmber {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Max number of users that can register
        final int MAX_USERS = 100;
        String[][] users = new String[MAX_USERS][2]; // [][0] = username, [][1] = password
        int userCount = 0;

        int choice;

        do {
            System.out.println("==== LOGIN SYSTEM ====");
            System.out.println("[1] Login");
            System.out.println("[2] Register");
            System.out.println("[3] Exit");
            System.out.print("Choose an option: ");
            choice = input.nextInt();
            input.nextLine(); // clear newline

            switch (choice) {
                case 1: // LOGIN
                    System.out.print("Enter username: ");
                    String loginUser = input.nextLine();
                    System.out.print("Enter password: ");
                    String loginPass = input.nextLine();

                    boolean found = false;
                    for (int i = 0; i < userCount; i++) {
                        if (users[i][0].equals(loginUser) && users[i][1].equals(loginPass)) {
                            System.out.println("Hello, " + loginUser + "!");
                            found = true;
                            break;
                        }
                    }

                    if (!found) {
                        System.out.println("Invalid username or password!");
                    }
                    System.out.println(); // blank line
                    break;

                case 2: // REGISTER
                    System.out.print("Enter new username: ");
                    String newUser = input.nextLine();

                    // Check if username already exists
                    boolean exists = false;
                    for (int i = 0; i < userCount; i++) {
                        if (users[i][0].equals(newUser)) {
                            exists = true;
                            break;
                        }
                    }

                    if (exists) {
                        System.out.println("Username already exists!");
                        System.out.println();
                        break;
                    }

                    System.out.print("Enter password: ");
                    String newPass = input.nextLine();
                    System.out.print("Confirm password: ");
                    String confirmPass = input.nextLine();

                    if (!newPass.equals(confirmPass)) {
                        System.out.println("Passwords do not match!");
                    } else {
                        users[userCount][0] = newUser;
                        users[userCount][1] = newPass;
                        userCount++;
                        System.out.println("Registration successful!");
                    }
                    System.out.println();
                    break;

                case 3: // EXIT
                    System.out.println("Goodbye!");
                    break;

                default:
                    System.out.println("Invalid option. Try again.\n");
                    break;
            }

        } while (choice != 3);

        input.close();
    

	}
}