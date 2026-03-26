interface Bank {
    double getInterestRate();
}

class SBI implements Bank {
    @Override
    public double getInterestRate() {
        return 7.5;
    }
}

class HDFC implements Bank {
    @Override
    public double getInterestRate() {
        return 8.0;
    }
}

class ICICI implements Bank {
    @Override
    public double getInterestRate() {
        return 7.8;
    }
}

public class BankDemo {
    public static void main(String[] args) {
        Bank sbi = new SBI();
        Bank hdfc = new HDFC();
        Bank icici = new ICICI();

        System.out.println("--- Bank Interest Rates ---");
        System.out.println("SBI Interest Rate: " + sbi.getInterestRate() + "%");
        System.out.println("HDFC Interest Rate: " + hdfc.getInterestRate() + "%");
        System.out.println("ICICI Interest Rate: " + icici.getInterestRate() + "%");
    }
}
