import java.util.Scanner;

public class ArrayAverage {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("How many numbers do you want to enter? ");
        int count = scanner.nextInt();

        if (count <= 0) {
            System.out.println("Please enter a positive count of numbers.");
            scanner.close();
            return;
        }

        double[] values = new double[count];
        double sum = 0.0;

        for (int i = 0; i < values.length; i++) {
            System.out.print("Enter value " + (i + 1) + ": ");
            values[i] = scanner.nextDouble();
            sum += values[i];
        }

        double average = sum / values.length;
        System.out.println("Average = " + average);

        scanner.close();
    }
}