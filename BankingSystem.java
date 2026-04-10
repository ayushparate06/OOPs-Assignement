public class BankingSystem {
    void withdraw() {
        synchronized (this) {
            System.out.println("Withdrawing");
        }
    }
    public static void main(String[] args) {
        BankingSystem b = new BankingSystem();
        b.withdraw();
    }
}