public class BankApplication {
    static void withdraw(double amount) throws Exception {
        if (amount > 1000) {
            throw new Exception("Amount too high");
        }
        System.out.println("Withdrawn: " + amount);
    }
    public static void main(String[] args) {
        try {
            withdraw(1500);
        } catch (Exception e) {
            System.out.println("Exception: " + e.getMessage());
        }
    }
}