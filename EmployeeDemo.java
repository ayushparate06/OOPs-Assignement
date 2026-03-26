import java.util.Scanner;

class Employee {
    private int empNo;
    private String eName;
    private double basic;
    private double hra;
    private double da;
    private double netpay;

    public Employee() {
        this.netpay = 0;
    }

    public void havedata() {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter Employee Number: ");
        empNo = scanner.nextInt();

        scanner.nextLine();
        System.out.print("Enter Employee Name: ");
        eName = scanner.nextLine();

        System.out.print("Enter Basic Salary: ");
        basic = scanner.nextDouble();

        scanner.close();
    }

    public void calculate() {
        hra = basic * 0.10;
        da = basic * 0.05;
        netpay = basic + hra + da;
    }

    public void dispdata() {
        System.out.println("\n--- Employee Salary Details ---");
        System.out.println("Employee Number: " + empNo);
        System.out.println("Employee Name: " + eName);
        System.out.println("Basic Salary: Rs. " + basic);
        System.out.println("HRA (10%): Rs. " + hra);
        System.out.println("DA (5%): Rs. " + da);
        System.out.println("Net Pay: Rs. " + netpay);
    }
}

public class EmployeeDemo {
    public static void main(String[] args) {
        Employee employee = new Employee();
        employee.havedata();
        employee.calculate();
        employee.dispdata();
    }
}
