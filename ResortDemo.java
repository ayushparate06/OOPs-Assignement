import java.util.Scanner;

class Resort {
    private int roomNo;
    private String guestName;
    private double dailyCharges;
    private int days;
    private double totalAmount;

    public Resort() {
        this.totalAmount = 0;
    }

    public void getInfo() {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter Room Number: ");
        roomNo = scanner.nextInt();

        scanner.nextLine();
        System.out.print("Enter Guest Name: ");
        guestName = scanner.nextLine();

        System.out.print("Enter Daily Charges (Rs.): ");
        dailyCharges = scanner.nextDouble();

        System.out.print("Enter Number of Days: ");
        days = scanner.nextInt();

        scanner.close();
    }

    public void compute() {
        totalAmount = dailyCharges * days;

        if (totalAmount > 11000) {
            totalAmount = totalAmount + (totalAmount * 0.02);
        }
    }

    public void dispInfo() {
        System.out.println("\n--- Resort Booking Details ---");
        System.out.println("Room Number: " + roomNo);
        System.out.println("Guest Name: " + guestName);
        System.out.println("Daily Charges: Rs. " + dailyCharges);
        System.out.println("Number of Days: " + days);
        System.out.println("Total Amount (with 2% extra if > 11000): Rs. " + totalAmount);
    }
}

public class ResortDemo {
    public static void main(String[] args) {
        Resort resort = new Resort();
        resort.getInfo();
        resort.compute();
        resort.dispInfo();
    }
}
