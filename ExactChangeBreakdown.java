
import java.util.Scanner;

public class ExactChangeBreakdown {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Paid Amount: ");
        int paid = sc.nextInt();

        System.out.print("Enter Ticket Fare: ");
        int fare = sc.nextInt();

        if (paid < fare) {
            System.out.println("Insufficient Amount");
        } else {
            int change = paid - fare;

            int[] notes = {500, 200, 100, 50, 20, 10, 5, 2, 1};

            System.out.println("Change Owed: Rs " + change);

            for (int note : notes) {
                int count = change / note;

                if (count > 0) {
                    System.out.println("Rs " + note + " x " + count);
                }

                change = change % note;
            }
        }

        sc.close();
    }
}
