public class UsernameValidator {
    public static void main(String[] args) {
        String username = "  John Doe  ";
        username = username.trim().toLowerCase();
        System.out.println("Validated username: " + username);
    }
}