import java.util.Scanner;

public class Login_System {
    private static final String USERNAME = "admin";
    private static final String PASSWORD = "1234";

    private static boolean validateLogin(String user, String pass) {
        return user.equals(USERNAME) && pass.equals(PASSWORD);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int attempts = 0;
        final int MAX_ATTEMPTS = 3;
        System.out.println("=== Login System ===");

        while (attempts < MAX_ATTEMPTS) {
            System.out.print("Enter Username: ");
            String user = sc.nextLine();
            System.out.print("Enter Password: ");
            String pass = sc.nextLine();

            if (validateLogin(user, pass)) {
                System.out.println("Login Successful! ");
                break;
            } else {
                attempts++;
                System.out.println("Login Failed! Attempts left: " + (MAX_ATTEMPTS - attempts));
                if (attempts == MAX_ATTEMPTS)
                    System.out.println("Access Denied!");
            }
        }

        sc.close();
    }
}
