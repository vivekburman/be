import java.io.*;
import java.util.*;

interface Shape {
    double area();
}

abstract class AbstractShape implements Shape {
    public abstract double area();
}

class Circle extends AbstractShape {
    private final double radius;
    Circle(double radius) { this.radius = radius; }
    public double area() { return Math.PI * radius * radius; }
}

class Rectangle extends AbstractShape {
    private final double width, height;
    Rectangle(double width, double height) { this.width = width; this.height = height; }
    public double area() { return width * height; }
}

class ShapeGroup implements Shape {
    private final List<Shape> shapes = new ArrayList<>();
    void add(Shape s) { shapes.add(s); }
    public double area() {
        double total = 0;
        for (Shape s : shapes) total += s.area();
        return total;
    }
}

public class Q01 {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int n = Integer.parseInt(br.readLine().trim());
        ShapeGroup group = new ShapeGroup();
        for (int i = 0; i < n; i++) {
            String[] parts = br.readLine().trim().split("\\s+");
            if (parts[0].equals("CIRCLE")) {
                group.add(new Circle(Double.parseDouble(parts[1])));
            } else {
                group.add(new Rectangle(Double.parseDouble(parts[1]), Double.parseDouble(parts[2])));
            }
        }
        System.out.printf("%.2f%n", group.area());
    }
}
