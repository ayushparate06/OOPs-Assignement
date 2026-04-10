public class EmailChecker {
    public static void main(String[] args) {
        String email = "john@gmail.com";
        if (email.contains("@gmail.com")) {
            System.out.println("Valid Gmail");
        } else {
            System.out.println("Invalid");
        }
    }
}