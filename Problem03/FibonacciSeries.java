public class FibonacciSeries {

    public static void main(String[] args) {
        int terms = 12; // Prints up to 89: 0, 1, 1, 2, 3, 5, 8, 13, 21, 34, 55, 89
        int first = 0;
        int second = 1;

        System.out.print("Fibonacci series: ");

        for (int i = 1; i <= terms; i++) {
            System.out.print(first);
            if (i < terms) {
                System.out.print(", ");
            }

            int next = first + second;
            first = second;
            second = next;
        }

        System.out.println();
    }
}