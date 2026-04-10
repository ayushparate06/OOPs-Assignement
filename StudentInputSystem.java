public class StudentInputSystem {
    public static void main(String[] args) {
        try {
            String ageStr = "abc";
            int age = Integer.parseInt(ageStr);
            System.out.println("Age: " + age);
        } catch (NumberFormatException e) {
            System.out.println("Invalid number");
        } catch (Exception e) {
            System.out.println("General exception");
        }
    }
}