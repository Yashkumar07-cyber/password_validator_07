import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter username: ");
        String username = sc.nextLine();

        System.out.print("Enter password: ");
        String password = sc.nextLine();

        UserAccount user = new UserAccount(username, password);
        SecurityValidator validator = new SecurityValidator();

        System.out.println("\nUsername: " + user.getUsername());

        if (validator.isValid(user.getPassword())) {
            System.out.println("Password Status: VALID");
        } else {
            System.out.println("Password Status: INVALID");
            System.out.println("Password must be at least 8 characters, contain a digit, and an uppercase letter.");
        }

        sc.close();
    }
}