abstract class Shape {
    protected String color;

    public Shape(String color) {
        this.color = color;
    }

    abstract public double calculate_area();

    public void display_info() {
        System.out.println("Color: " + color + ", Area: " + calculate_area());
    }
}

class Circle extends Shape {
    private double radius;

    public Circle(String color, double radius) {
        super(color);
        this.radius = radius;
    }

    @Override
    public double calculate_area() {
        return 3.14 * radius * radius;
    }
}

class RectangleShape extends Shape {
    private double length;
    private double width;

    public RectangleShape(String color, double length, double width) {
        super(color);
        this.length = length;
        this.width = width;
    }

    @Override
    public double calculate_area() {
        return length * width;
    }
}

public class ShapeDemo {
    public static void main(String[] args) {
        Circle circle = new Circle("Red", 5.0);
        RectangleShape rectangle = new RectangleShape("Blue", 4.0, 6.0);

        System.out.println("Circle Details:");
        circle.display_info();

        System.out.println("\nRectangle Details:");
        rectangle.display_info();
    }
}
