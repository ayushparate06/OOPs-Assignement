public class MusicPlayer extends Thread {
    public void run() {
        System.out.println("Playing music");
    }
    public static void main(String[] args) {
        MusicPlayer mp = new MusicPlayer();
        mp.start();
    }
}