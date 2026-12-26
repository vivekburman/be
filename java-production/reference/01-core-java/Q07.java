import java.io.*;

sealed interface Shape permits Circle, Rectangle, Triangle {}
record Circle(double radius) implements Shape {}
record Rectangle(double width, double height) implements Shape {}
record Triangle(double base, double height) implements Shape {}

public class Q07 {
    static double area(Shape shape) {
        return switch (shape) {
            case Circle c -> Math.PI * c.radius() * c.radius();
            case Rectangle r -> r.width() * r.height();
            case Triangle t -> 0.5 * t.base() * t.height();
        };
    }

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int n = Integer.parseInt(br.readLine().trim());
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < n; i++) {
            String[] parts = br.readLine().trim().split("\\s+");
            Shape shape = switch (parts[0]) {
                case "CIRCLE" -> new Circle(Double.parseDouble(parts[1]));
                case "RECTANGLE" -> new Rectangle(Double.parseDouble(parts[1]), Double.parseDouble(parts[2]));
                case "TRIANGLE" -> new Triangle(Double.parseDouble(parts[1]), Double.parseDouble(parts[2]));
                default -> throw new IllegalArgumentException(parts[0]);
            };
            sb.append(String.format("%.2f%n", area(shape)));
        }
        System.out.print(sb);
    }
}
