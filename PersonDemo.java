public class PersonDemo {
    private String name;
    private int age;

    public PersonDemo(String name, int age) {
        this.name = name;
        this.age = age;
    }

    public void displayInfo() {
        System.out.println("Name: " + name + ", Age: " + age);
    }

    public static void main(String[] args) {
        PersonDemo person1 = new PersonDemo("Ayush", 25);
        PersonDemo person2 = new PersonDemo("Priya", 23);

        person1.displayInfo();
        person2.displayInfo();
    }
}
