public class DownloadManager implements Runnable {
    public void run() {
        System.out.println("Downloading");
    }
    public static void main(String[] args) {
        Thread t = new Thread(new DownloadManager());
        t.start();
    }
}