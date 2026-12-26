import java.io.*;

public class Q08 {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        String s1 = br.readLine().trim();
        String s2 = br.readLine().trim();

        if (s1.length() != s2.length()) {
            System.out.println("NO");
            return;
        }
        int[] counts = new int[26];
        for (char c : s1.toCharArray()) counts[c - 'a']++;
        for (char c : s2.toCharArray()) counts[c - 'a']--;
        for (int c : counts) {
            if (c != 0) {
                System.out.println("NO");
                return;
            }
        }
        System.out.println("YES");
    }
}
