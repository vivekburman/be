import java.io.*;
import java.util.*;

class MaxFinder<T extends Comparable<T>> {
    T max(List<T> items) {
        T best = items.get(0);
        for (T item : items) {
            if (item.compareTo(best) > 0) {
                best = item;
            }
        }
        return best;
    }
}

public class Q02 {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        String type = br.readLine().trim();
        int n = Integer.parseInt(br.readLine().trim());
        String[] parts = br.readLine().trim().split("\\s+");

        if (type.equals("INT")) {
            List<Integer> items = new ArrayList<>();
            for (int i = 0; i < n; i++) items.add(Integer.parseInt(parts[i]));
            MaxFinder<Integer> finder = new MaxFinder<>();
            System.out.println(finder.max(items));
        } else {
            List<String> items = new ArrayList<>();
            for (int i = 0; i < n; i++) items.add(parts[i]);
            MaxFinder<String> finder = new MaxFinder<>();
            System.out.println(finder.max(items));
        }
    }
}
