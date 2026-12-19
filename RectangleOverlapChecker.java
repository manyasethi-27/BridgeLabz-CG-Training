import java.util.Scanner;

public class RectangleOverlapChecker {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter Zone 1 coordinates:");
        System.out.print("x1: ");
        double x1 = sc.nextDouble();

        System.out.print("y1: ");
        double y1 = sc.nextDouble();

        System.out.print("x2: ");
        double x2 = sc.nextDouble();

        System.out.print("y2: ");
        double y2 = sc.nextDouble();

        System.out.println("Enter Zone 2 coordinates:");
        System.out.print("x3: ");
        double x3 = sc.nextDouble();

        System.out.print("y3: ");
        double y3 = sc.nextDouble();

        System.out.print("x4: ");
        double x4 = sc.nextDouble();

        System.out.print("y4: ");
        double y4 = sc.nextDouble();

        double width = Math.min(x2, x4) - Math.max(x1, x3);
        double height = Math.min(y2, y4) - Math.max(y1, y3);

        if (width > 0 && height > 0) {
            double area = width * height;

            System.out.printf("Zones Overlap: Yes | Overlap Area: %.0f sq.m%n", area);
        }
        else {
            System.out.println("Zones Overlap: No | Overlap Area: 0 sq.m");
        }

        sc.close();
    }
}