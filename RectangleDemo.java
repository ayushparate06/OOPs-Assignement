class Rectangle {
    private double length;
    private double width;

    public Rectangle(double length, double width) {
        this.length = length;
        this.width = width;
    }

    public double area() {
        return length * width;
    }

    public void displayInfo() {
        System.out.println("Length: " + length + ", Width: " + width + ", Area: " + area());
    }
}

public class RectangleDemo {
    public static void main(String[] args) {
        Rectangle rect1 = new Rectangle(5.0, 10.0);
        Rectangle rect2 = new Rectangle(7.5, 12.5);

        System.out.println("Rectangle 1:");
        rect1.displayInfo();

        System.out.println("\nRectangle 2:");
        rect2.displayInfo();
    }
}
