import java.util.Scanner;

public class CourierChargeCalculator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Zone (N/S/E/W): ");
        char zone = sc.next().toUpperCase().charAt(0);

        System.out.print("Enter Weight (kg): ");
        double weight = sc.nextDouble();

        System.out.print("Is Hazardous? (Yes/No): ");
        String h = sc.next();

        System.out.print("Is Priority? (Yes/No): ");
        String p = sc.next();

        boolean hazardous = h.equalsIgnoreCase("Yes");
        boolean priority = p.equalsIgnoreCase("Yes");

        double rate = 0;

        switch (zone) {
            case 'N': rate = 12; break;
            case 'S': rate = 15; break;
            case 'E': rate = 18; break;
            case 'W': rate = 14; break;
            default:
                System.out.println("Invalid Zone");
                return;
        }

        double baseCharge = weight * rate;

        double heavyFee = 0;
        if (weight > 50) {
            heavyFee = baseCharge * 0.10;
        }

        double hazardFee = hazardous ? 500 : 0;

        double total = baseCharge + heavyFee + hazardFee;

        if (priority) {
            total = total * 1.25;
        }

        System.out.printf("Zone Base Charge  : Rs %.2f%n", baseCharge);
        System.out.printf("Heavy Fee (10%%)   : Rs %.2f%n", heavyFee);
        System.out.printf("Hazard Escort Fee : Rs %.2f%n", hazardFee);
        System.out.printf("Priority Total    : Rs %.2f%n", total);

        sc.close();
    }
}