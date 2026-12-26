import java.io.*;
import java.util.*;

public class Q01 {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int n = Integer.parseInt(br.readLine().trim());
        List<String[]> people = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            people.add(br.readLine().trim().split("\\s+"));
        }
        people.sort(Comparator.comparingInt((String[] p) -> Integer.parseInt(p[1])).reversed());
        StringBuilder sb = new StringBuilder();
        for (String[] p : people) {
            sb.append(p[0]).append(' ').append(p[1]).append('\n');
        }
        System.out.print(sb);
    }
}
