public class StudentNameComparison {
    public static void main(String[] args) {
        String name1 = "John";
        String name2 = "john";
        System.out.println("Case sensitive: " + name1.equals(name2));
        System.out.println("Case insensitive: " + name1.equalsIgnoreCase(name2));
    }
}