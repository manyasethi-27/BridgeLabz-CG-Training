import java.util.Scanner;

public class TrainArrivalTimeCalculator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Departure Time (HH:MM): ");
        String time = sc.next();

        System.out.print("Enter Travel Duration (minutes): ");
        int duration = sc.nextInt();

        String[] parts = time.split(":");

        int hour = Integer.parseInt(parts[0]);
        int minute = Integer.parseInt(parts[1]);

        int totalMinutes = (hour * 60) + minute + duration;

        int days = totalMinutes / 1440;
        int remainingMinutes = totalMinutes % 1440;

        int arrivalHour = remainingMinutes / 60;
        int arrivalMinute = remainingMinutes % 60;

        System.out.printf("Arrival Time: %02d:%02d (+%d day)%n",
                arrivalHour, arrivalMinute, days);

        sc.close();
    }
}