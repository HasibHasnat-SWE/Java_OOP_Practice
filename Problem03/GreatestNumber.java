import java.util.Scanner;

public class GreatestNumber {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("How many numbers are in the series? ");
        int n = scanner.nextInt();

        if (n <= 0) {
            System.out.println("Please enter a positive series length.");
            scanner.close();
            return;
        }

        int[] series = new int[n];
        for (int i = 0; i < series.length; i++) {
            System.out.print("Enter number " + (i + 1) + ": ");
            series[i] = scanner.nextInt();
        }

        int greatest = series[0];
        for (int i = 1; i < series.length; i++) {
            if (series[i] > greatest) {
                greatest = series[i];
            }
        }

        System.out.println("Greatest number = " + greatest);

        scanner.close();
    }
}