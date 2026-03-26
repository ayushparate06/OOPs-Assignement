import java.util.Scanner;

class CarRental {
    private String carType;
    private int rentDays;
    private double rentAmount;

    public CarRental(String carType, int rentDays) {
        this.carType = carType;
        this.rentDays = rentDays;
        this.rentAmount = 0;
    }

    public void getCar() {
        System.out.println("Car selected: " + carType);
    }

    public void getRent() {
        switch (carType.toLowerCase()) {
            case "small":
                rentAmount = 1000 * rentDays;
                break;
            case "van":
                rentAmount = 800 * rentDays;
                break;
            case "suv":
                rentAmount = 2500 * rentDays;
                break;
            default:
                System.out.println("Invalid car type!");
                rentAmount = 0;
        }
        System.out.println("Rent calculated: Rs. " + rentAmount);
    }

    public void showCar() {
        System.out.println("\n--- Car Rental Details ---");
        System.out.println("Car Type: " + carType);
        System.out.println("Rental Days: " + rentDays);
        System.out.println("Total Rent: Rs. " + rentAmount);
    }
}

public class CarRentalDemo {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter car type (Small/Van/SUV): ");
        String carType = scanner.nextLine();

        System.out.print("Enter rental days: ");
        int days = scanner.nextInt();

        CarRental rental = new CarRental(carType, days);
        rental.getCar();
        rental.getRent();
        rental.showCar();

        scanner.close();
    }
}
