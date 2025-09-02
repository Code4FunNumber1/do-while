import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String password;
        boolean isValid = false;

        System.out.println("=== PASSWORD VALIDATOR ===");
        System.out.println("Password Requirements:");
        System.out.println("- At least 8 characters long");
        System.out.println("- At least one uppercase letter");
        System.out.println("- At least one lowercase letter");
        System.out.println("- At least one digit (0-9)");
        System.out.println();

        boolean hasMinLength;
        boolean hasUpperCase;
        boolean hasLowerCase;
        boolean hasDigit;

        do {
            System.out.print("Enter a password: ");
            password = scanner.nextLine();
            hasMinLength = hasMinimumLength(password);
            if (!hasMinLength) {
                System.out.println("Password length Minimum not met. ");
            }
            hasUpperCase = hasUppercase(password);
            if (!hasUpperCase) {
                System.out.println("Password Uppercase requirement not met. ");
            }
            hasLowerCase = hasLowercase(password);
            if (!hasLowerCase) {
                System.out.println("Password Lowercase requirement not met. ");
            }
            hasDigit = hasDigit(password);
            if (!hasDigit) {
                System.out.println("Password Digit requirement not met. ");
            }

        } while (!hasMinLength || !hasLowerCase || !hasUpperCase || !hasDigit);

        System.out.println("Your password is valid");

        scanner.close();

    }

    public static boolean hasMinimumLength(String password) {
        return  password.length() >= 8;
    }

    public static boolean hasUppercase(String password) {
        int i = 0;
        while(i < password.length()) {
            if(Character.isUpperCase(password.charAt(i))) {
                return true;
            }
            i++;
        }

        return false;

    }

    public static boolean hasLowercase(String password) {
        int i = 0;
        while(i < password.length()) {
            if(Character.isLowerCase(password.charAt(i))) {
                return true;
            }
            i++;
        }
        return false;
    }

    public static boolean hasDigit(String password) {
        int i = 0;
        while(i < password.length()) {
            if(Character.isDigit(password.charAt(i))) {
                return true;
            }
            i++;
        }
        return false;
    }
}