import java.util.Scanner;

public class PIN {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int correctPin = 1234;
        int attempts = 3;
        boolean access = false;

        for (int i = 1; i <= attempts; i++) {
            System.out.print("Enter your 4-digit PIN: ");
            int pin = sc.nextInt();

            if (pin == correctPin) {
                System.out.println("Access Granted");
                access = true;
                break;
            } else {
                System.out.println("Incorrect PIN");
                System.out.println("Remaining attempts: " + (attempts - i));
            }
        }

        if (!access) {
            System.out.println("Account Temporarily Locked");
        }
    }
}