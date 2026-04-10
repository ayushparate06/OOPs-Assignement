class Bank {
    final double interestRate = 0.05;
    double calculateInterest(double principal) {
        return principal * interestRate;
    }
}

public class BankInterestDemo {
    public static void main(String[] args) {
        Bank b = new Bank();
        System.out.println("Interest: " + b.calculateInterest(1000));
    }
}