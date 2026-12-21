import java.util.Scanner;

public class UniversityEndingScoreConverter {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter marks of three subjects: ");
        double m1 = sc.nextDouble();
        double m2 = sc.nextDouble();
        double m3 = sc.nextDouble();

        double percentage = (m1 + m2 + m3) / 3;
        double score = percentage / 10;

        String standing;

        if (m1 < 40 || m2 < 40 || m3 < 40) {
            standing = "Fail";
        } else if (score >= 8.5 && m1 >= 50
                && m2 >= 50 && m3 >= 50) {
            standing = "First Division with Distinction";
        } else if (score >= 6.0) {
            standing = "First Division";
        } else if (score >= 4.0) {
            standing = "Pass";
        } else {
            standing = "Fail";
        }

        System.out.printf("Percentage: %.2f%% | Score: %.2f/10 | Standing: %s%n",
                percentage, score, standing);

        sc.close();
    }
}

