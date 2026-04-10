class Student {
    String name;
    int id;
    Student(String name, int id) {
        this.name = name;
        this.id = id;
    }
    public String toString() {
        return "Student{name='" + name + "', id=" + id + "}";
    }
}

public class StudentToStringDemo {
    public static void main(String[] args) {
        Student s = new Student("John", 1);
        System.out.println(s.toString());
    }
}