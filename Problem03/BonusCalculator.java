import java.util.Scanner;

public class BonusCalculator {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter target sales percentage achieved (e.g., 95): ");
        double targetSales = scanner.nextDouble();

        System.out.print("Enter attendance percentage (e.g., 100): ");
        double attendance = scanner.nextDouble();

        int bonusPercent;

        if (targetSales >= 95 && attendance >= 100) {
            bonusPercent = 60;
        } else if (targetSales >= 95 && attendance >= 90) {
            bonusPercent = 40;
        } else if (targetSales >= 80 && attendance >= 100) {
            bonusPercent = 40;
        } else if (targetSales >= 80 && attendance >= 90) {
            bonusPercent = 20;
        } else {
            bonusPercent = 5;
        }

        System.out.println("Bonus: " + bonusPercent + "%");

        scanner.close();
    }
}