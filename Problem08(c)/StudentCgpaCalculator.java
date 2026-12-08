import java.util.Scanner;

public class StudentCgpaCalculator {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        final int NUM_STUDENTS = 5;
        final int NUM_SUBJECTS = 5;

        double[] credits = new double[NUM_SUBJECTS];
        double[][] gradePoints = new double[NUM_STUDENTS][NUM_SUBJECTS];

        System.out.println("Enter credits (weights) for " + NUM_SUBJECTS + " subjects:");
        double totalCredits = 0.0;
        for (int j = 0; j < NUM_SUBJECTS; j++) {
            System.out.print("Subject " + (j + 1) + " credits: ");
            credits[j] = scanner.nextDouble();
            totalCredits += credits[j];
        }

        if (totalCredits <= 0) {
            System.out.println("Total credits must be greater than 0 to compute CGPA.");
            scanner.close();
            return;
        }

        System.out.println("\nEnter grade points for " + NUM_STUDENTS + " students across " + NUM_SUBJECTS + " subjects:");
        for (int i = 0; i < NUM_STUDENTS; i++) {
            System.out.println("--- Student " + (i + 1) + " ---");
            for (int j = 0; j < NUM_SUBJECTS; j++) {
                System.out.print("  Subject " + (j + 1) + " grade point: ");
                gradePoints[i][j] = scanner.nextDouble();
            }
        }

        System.out.println("\n=== CGPA Results ===");
        for (int i = 0; i < NUM_STUDENTS; i++) {
            double weightedSum = 0.0;
            for (int j = 0; j < NUM_SUBJECTS; j++) {
                weightedSum += gradePoints[i][j] * credits[j];
            }
            double cgpa = weightedSum / totalCredits;
            System.out.printf("Student %d CGPA: %.2f%n", (i + 1), cgpa);
        }

        scanner.close();
    }
}