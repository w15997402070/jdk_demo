// Sealed Classes - JDK 15特性
public sealed class Shape
    permits Circle, Rectangle {
}

public final class Circle extends Shape {
    private final double radius;
    public Circle(double radius) {
        this.radius = radius;
    }
    public double area() {
        return Math.PI * radius * radius;
    }
}

public final class Rectangle extends Shape {
    private final double width, height;
    public Rectangle(double width, double height) {
        this.width = width;
        this.height = height;
    }
    public double area() {
        return width * height;
    }
}

public class Jdk15Example {
    public static void main(String[] args) {
        System.out.println("=== JDK 15 Features ===");
        
        // Sealed Classes
        Shape circle = new Circle(5);
        Shape rect = new Rectangle(4, 6);
        System.out.println("\nCircle area: " + circle.area());
        System.out.println("Rectangle area: " + rect.area());
        
        // Text Blocks (正式版)
        String json = """
            {
                "name": "Alice",
                "age": 30
            }
            """;
        System.out.println("\nText Block:");
        System.out.println(json);
        
        System.out.println("\n=== JDK 15 Demo Complete ===");
    }
}
