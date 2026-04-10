import java.util.StringTokenizer;

public class WordCounter {
    public static void main(String[] args) {
        String text = "Hello world this is Java";
        StringTokenizer st = new StringTokenizer(text);
        System.out.println("Word count: " + st.countTokens());
    }
}