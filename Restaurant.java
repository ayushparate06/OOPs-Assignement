public class Restaurant {
    int food = 0;
    synchronized void produce() {
        food++;
        notify();
        System.out.println("Produced");
    }
    synchronized void consume() {
        while (food == 0) {
            try {
                wait();
            } catch (InterruptedException e) {}
        }
        food--;
        System.out.println("Consumed");
    }
    public static void main(String[] args) {
        Restaurant r = new Restaurant();
        Thread producer = new Thread(() -> r.produce());
        Thread consumer = new Thread(() -> r.consume());
        consumer.start();
        producer.start();
    }
}