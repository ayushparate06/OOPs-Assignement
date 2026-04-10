public class ATMWithdrawal {
    public static void main(String[] args) {
        double balance = 100;
        double amount = 200;
        if (amount > balance) {
            throw new RuntimeException("Insufficient balance");
        }
        System.out.println("Withdrawal successful");
    }
}