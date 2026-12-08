import java.util.Scanner;

public class ReverseSeries {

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

        // Reverse elements in-place using two pointers
        int left = 0;
        int right = series.length - 1;
        while (left < right) {
            int temp = series[left];
            series[left] = series[right];
            series[right] = temp;
            left++;
            right--;
        }

        System.out.print("Reversed series: ");
        for (int i = 0; i < series.length; i++) {
            System.out.print(series[i] + (i < series.length - 1 ? ", " : "\n"));
        }

        scanner.close();
    }
}