import java.io.*;
import java.util.*;
import java.util.stream.*;

record Employee(String name, String department, int salary) {}

public class Q06 {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int n = Integer.parseInt(br.readLine().trim());
        List<Employee> employees = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            String[] parts = br.readLine().trim().split(",");
            employees.add(new Employee(parts[0], parts[1], Integer.parseInt(parts[2])));
        }

        Map<String, Integer> totals = employees.stream()
                .collect(Collectors.groupingBy(Employee::department,
                        TreeMap::new,
                        Collectors.summingInt(Employee::salary)));

        StringBuilder sb = new StringBuilder();
        for (Map.Entry<String, Integer> entry : totals.entrySet()) {
            sb.append(entry.getKey()).append(' ').append(entry.getValue()).append('\n');
        }
        System.out.print(sb);
    }
}
