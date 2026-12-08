import java.util.Scanner;

public class MedalEligibility {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter GPA / grade point (e.g., 3.75): ");
        double grade = scanner.nextDouble();

        System.out.print("Did the student complete the semester? (true/false): ");
        boolean completedSemester = scanner.nextBoolean();

        if (completedSemester) {
            if (grade >= 3.5) {
                System.out.println("Congratulations! The student qualifies for a medal.");
            } else {
                System.out.println("Semester completed, but grade is below 3.5. No medal.");
            }
        } else {
            System.out.println("Semester not completed. No medal.");
        }

        scanner.close();
    }
}