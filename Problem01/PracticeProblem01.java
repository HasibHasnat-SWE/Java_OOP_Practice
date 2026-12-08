import java.util.Scanner;

public class PracticeProblem01 {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // 1. Area of a triangle: 0.5 * base * height
        System.out.print("Enter base of triangle: ");
        double base = scanner.nextDouble();
        System.out.print("Enter height of triangle: ");
        double height = scanner.nextDouble();
        double triangleArea = 0.5 * base * height;
        System.out.println("1. Area of triangle = " + triangleArea);

        // 2. Volume of a ball (sphere): (4/3) * pi * radius^3
        System.out.print("\nEnter radius of ball: ");
        double ballRadius = scanner.nextDouble();
        double ballVolume = (4.0 / 3.0) * Math.PI * Math.pow(ballRadius, 3);
        System.out.println("2. Volume of ball = " + ballVolume);

        // 3. Area of a circle: pi * radius^2
        System.out.print("\nEnter radius of circle: ");
        double circleRadius = scanner.nextDouble();
        double circleArea = Math.PI * Math.pow(circleRadius, 2);
        System.out.println("3. Area of circle = " + circleArea);

        // 4. Convert Celsius to Fahrenheit: C / 5 = (F - 32) / 9  =>  F = (9 * C / 5) + 32
        System.out.print("\nEnter temperature in Celsius: ");
        double celsius = scanner.nextDouble();
        double fahrenheit = (9.0 * celsius / 5.0) + 32.0;
        System.out.println("4. Temperature in Fahrenheit = " + fahrenheit);

        // 5. Area of an equilateral triangle: (sqrt(3) / 4) * arm^2
        System.out.print("\nEnter arm (side) of equilateral triangle: ");
        double arm = scanner.nextDouble();
        double equilateralArea = (Math.sqrt(3) / 4.0) * Math.pow(arm, 2);
        System.out.println("5. Area of equilateral triangle = " + equilateralArea);

        // 6. Area of a triangle using sides a, b, c (Heron's formula)
        System.out.print("\nEnter side a: ");
        double a = scanner.nextDouble();
        System.out.print("Enter side b: ");
        double b = scanner.nextDouble();
        System.out.print("Enter side c: ");
        double c = scanner.nextDouble();
        double s = (a + b + c) / 2.0;
        double heronArea = Math.sqrt(s * (s - a) * (s - b) * (s - c));
        System.out.println("6. Area of triangle (Heron's formula) = " + heronArea);

        scanner.close();
    }
}