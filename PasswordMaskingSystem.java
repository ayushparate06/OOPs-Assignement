public class PasswordMaskingSystem {
    public static void main(String[] args) {
        String password = "password";
        int len = password.length();
        String masked = "*".repeat(len - 2) + password.substring(len - 2);
        System.out.println("Masked: " + masked);
    }
}