import java.io.*;
import java.util.*;

sealed interface LineItem permits PhysicalItem, DigitalItem {
    String name();
    int quantity();
    double unitPrice();
    default double cost() { return quantity() * unitPrice(); }
}
record PhysicalItem(String name, int quantity, double unitPrice, double weightKg) implements LineItem {}
record DigitalItem(String name, int quantity, double unitPrice) implements LineItem {}

public class Q08 {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int n = Integer.parseInt(br.readLine().trim());
        List<LineItem> items = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            String[] parts = br.readLine().trim().split("\\s+");
            if (parts[0].equals("PHYSICAL")) {
                items.add(new PhysicalItem(parts[1], Integer.parseInt(parts[2]),
                        Double.parseDouble(parts[3]), Double.parseDouble(parts[4])));
            } else {
                items.add(new DigitalItem(parts[1], Integer.parseInt(parts[2]),
                        Double.parseDouble(parts[3])));
            }
        }

        double totalCost = items.stream().mapToDouble(LineItem::cost).sum();

        long physicalCount = items.stream().filter(it -> it instanceof PhysicalItem).count();
        long digitalCount = items.stream().filter(it -> it instanceof DigitalItem).count();

        Optional<LineItem> mostExpensive = items.stream()
                .max(Comparator.comparingDouble(LineItem::cost));

        System.out.printf("%.2f%n", totalCost);
        System.out.println("PHYSICAL " + physicalCount + " DIGITAL " + digitalCount);
        System.out.println(mostExpensive.map(LineItem::name).orElse("NONE"));
    }
}
