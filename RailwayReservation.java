public class RailwayReservation {
    static int seats = 1;
    synchronized void book() {
        if (seats > 0) {
            seats--;
            System.out.println("Booked");
        } else {
            System.out.println("No seats");
        }
    }
    public static void main(String[] args) {
        RailwayReservation r = new RailwayReservation();
        Thread t1 = new Thread(() -> r.book());
        Thread t2 = new Thread(() -> r.book());
        t1.start();
        t2.start();
    }
}