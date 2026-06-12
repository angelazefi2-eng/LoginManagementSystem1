import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        String password;

        while (true) {
            System.out.print("Enter password: ");
            password = scanner.nextLine();

            boolean isValid = checkPassword(password);

            if (isValid) {
                System.out.println("Password is valid!");
                break;
            }
        }

        scanner.close();
    }

    public static boolean checkPassword(String password) {

        boolean hasUpper = false;
        boolean hasLower = false;
        boolean hasDigit = false;

        if (password.length() < 8) {
            System.out.println("Password must be at least 8 characters long.");
            return false;
        }

        for (char c : password.toCharArray()) {

            if (Character.isUpperCase(c)) {
                hasUpper = true;
            } else if (Character.isLowerCase(c)) {
                hasLower = true;
            } else if (Character.isDigit(c)) {
                hasDigit = true;
            }
        }
        if (!hasUpper) {
            System.out.println("Password must contain at least 1 uppercase letter.");
        }
        if (!hasLower) {
            System.out.println("Password must contain at least 1 lowercase letter.");
        }
        if (!hasDigit) {
            System.out.println("Password must contain at least 1 digit.");
        }
        return hasUpper && hasLower && hasDigit;
    }
}