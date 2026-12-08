public class PrintSeries {

    public static void main(String[] args) {
        // --- Series 1: 2, 4, 6, 8, 10, 12, 14, 16, 18, 20 ---
        System.out.println("Series 1 (Even 2 to 20):");

        System.out.print("for loop:      ");
        for (int i = 2; i <= 20; i += 2) {
            System.out.print(i + (i < 20 ? ", " : "\n"));
        }

        System.out.print("while loop:    ");
        int w1 = 2;
        while (w1 <= 20) {
            System.out.print(w1 + (w1 < 20 ? ", " : "\n"));
            w1 += 2;
        }

        System.out.print("do-while loop: ");
        int d1 = 2;
        do {
            System.out.print(d1 + (d1 < 20 ? ", " : "\n"));
            d1 += 2;
        } while (d1 <= 20);

        // --- Series 2: 1, 3, 5, 7, 9, 11, 13, 15, 17, 19 ---
        System.out.println("\nSeries 2 (Odd 1 to 19):");

        System.out.print("for loop:      ");
        for (int i = 1; i <= 19; i += 2) {
            System.out.print(i + (i < 19 ? ", " : "\n"));
        }

        System.out.print("while loop:    ");
        int w2 = 1;
        while (w2 <= 19) {
            System.out.print(w2 + (w2 < 19 ? ", " : "\n"));
            w2 += 2;
        }

        System.out.print("do-while loop: ");
        int d2 = 1;
        do {
            System.out.print(d2 + (d2 < 19 ? ", " : "\n"));
            d2 += 2;
        } while (d2 <= 19);
    }
}