import java.io.*;
import java.net.*;
import java.util.regex.*;

public class Q08 {
    static final Pattern JSON_PATTERN = Pattern.compile(
            "\\{\"name\":\"([^\"]*)\",\"age\":(\\d+),\"city\":\"([^\"]*)\"\\}");

    static String toJson(String name, int age, String city) {
        return "{\"name\":\"" + name + "\",\"age\":" + age + ",\"city\":\"" + city + "\"}";
    }

    static String[] fromJson(String json) {
        Matcher matcher = JSON_PATTERN.matcher(json);
        if (!matcher.matches()) {
            throw new IllegalArgumentException("unexpected JSON shape: " + json);
        }
        return new String[]{matcher.group(1), matcher.group(2), matcher.group(3)};
    }

    public static void main(String[] args) throws Exception {
        BufferedReader stdin = new BufferedReader(new InputStreamReader(System.in));
        int n = Integer.parseInt(stdin.readLine().trim());
        String[] requests = new String[n];
        for (int i = 0; i < n; i++) {
            requests[i] = stdin.readLine();
        }

        ServerSocket serverSocket = new ServerSocket(0);
        int port = serverSocket.getLocalPort();

        Thread serverThread = new Thread(() -> {
            try (Socket client = serverSocket.accept();
                 BufferedReader in = new BufferedReader(new InputStreamReader(client.getInputStream()));
                 PrintWriter out = new PrintWriter(client.getOutputStream(), true)) {
                String line;
                while ((line = in.readLine()) != null) {
                    String[] fields = fromJson(line);
                    String name = fields[0];
                    int age = Integer.parseInt(fields[1]);
                    String city = fields[2];
                    out.println(toJson(name, age + 1, city));
                }
            } catch (IOException e) {
                // connection closed
            }
        });
        serverThread.start();

        StringBuilder sb = new StringBuilder();
        try (Socket socket = new Socket("localhost", port);
             PrintWriter out = new PrintWriter(socket.getOutputStream(), true);
             BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()))) {
            for (int i = 0; i < n; i++) {
                String[] parts = requests[i].split(",");
                String name = parts[0];
                int age = Integer.parseInt(parts[1]);
                String city = parts[2];

                out.println(toJson(name, age, city));
                String[] result = fromJson(in.readLine());

                if (i > 0) sb.append('\n');
                sb.append(result[0]).append(' ').append(result[1]).append(' ').append(result[2]);
            }
        }
        System.out.println(sb);

        serverThread.join();
        serverSocket.close();
    }
}
