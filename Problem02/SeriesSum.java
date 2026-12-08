public class SeriesSum {

    public static void main(String[] args) {
        // --- Sum of Series 1 (2 + 4 + ... + 20 = 110) ---
        int forSumEven = 0;
        for (int i = 2; i <= 20; i += 2) {
            forSumEven += i;
        }

        int whileSumEven = 0;
        int w1 = 2;
        while (w1 <= 20) {
            whileSumEven += w1;
            w1 += 2;
        }

        int doWhileSumEven = 0;
        int d1 = 2;
        do {
            doWhileSumEven += d1;
            d1 += 2;
        } while (d1 <= 20);

        System.out.println("Sum of Series 1 (2 to 20):");
        System.out.println("  for loop:      " + forSumEven);
        System.out.println("  while loop:    " + whileSumEven);
        System.out.println("  do-while loop: " + doWhileSumEven);

        // --- Sum of Series 2 (1 + 3 + ... + 19 = 100) ---
        int forSumOdd = 0;
        for (int i = 1; i <= 19; i += 2) {
            forSumOdd += i;
        }

        int whileSumOdd = 0;
        int w2 = 1;
        while (w2 <= 19) {
            whileSumOdd += w2;
            w2 += 2;
        }

        int doWhileSumOdd = 0;
        int d2 = 1;
        do {
            doWhileSumOdd += d2;
            d2 += 2;
        } while (d2 <= 19);

        System.out.println("\nSum of Series 2 (1 to 19):");
        System.out.println("  for loop:      " + forSumOdd);
        System.out.println("  while loop:    " + whileSumOdd);
        System.out.println("  do-while loop: " + doWhileSumOdd);
    }
}