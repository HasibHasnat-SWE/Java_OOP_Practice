import java.util.Scanner;

public class CheckPositiveInteger {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter a value: ");

        if (scanner.hasNextInt()) {
            int number = scanner.nextInt();
            if (number > 0) {
                System.out.println(number + " is a positive integer.");
            } else if (number == 0) {
                System.out.println("0 is neither positive nor negative.");
            } else {
                System.out.println(number + " is a negative integer, not positive.");
            }
        } else {
            String invalidInput = scanner.next();
            System.out.println("\"" + invalidInput + "\" is not an integer.");
        }

        scanner.close();
    }
}