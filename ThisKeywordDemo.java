class Employee {
    String name;
    double salary;
    Employee(String name, double salary) {
        this.name = name;
        this.salary = salary;
    }
    void display() {
        System.out.println("Name: " + this.name + ", Salary: " + this.salary);
    }
}

public class ThisKeywordDemo {
    public static void main(String[] args) {
        Employee e = new Employee("John", 50000);
        e.display();
    }
}