class Staff {
    void work() {
        System.out.println("Staff working");
    }
}

class Doctor extends Staff {
    void work() {
        System.out.println("Doctor treating patients");
    }
}

class Nurse extends Staff {
    void work() {
        System.out.println("Nurse assisting");
    }
}

class Receptionist extends Staff {
    void work() {
        System.out.println("Receptionist managing appointments");
    }
}

public class StaffDemo {
    public static void main(String[] args) {
        Staff s1 = new Doctor();
        s1.work();
        Staff s2 = new Nurse();
        s2.work();
        Staff s3 = new Receptionist();
        s3.work();
    }
}