import java.io.*;
import java.util.regex.*;

public class Q07 {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        String json = br.readLine().trim();

        Pattern pattern = Pattern.compile(
                "\\{\"name\":\"([^\"]*)\",\"age\":(\\d+),\"city\":\"([^\"]*)\"\\}");
        Matcher matcher = pattern.matcher(json);
        if (!matcher.matches()) {
            throw new IllegalArgumentException("unexpected JSON shape: " + json);
        }
        String name = matcher.group(1);
        int age = Integer.parseInt(matcher.group(2));
        String city = matcher.group(3);

        System.out.println(name + " " + age + " " + city);
    }
}
