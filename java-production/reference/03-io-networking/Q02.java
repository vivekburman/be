import java.io.*;
import java.net.*;

public class Q02 {
    public static void main(String[] args) throws Exception {
        BufferedReader stdin = new BufferedReader(new InputStreamReader(System.in));
        int n = Integer.parseInt(stdin.readLine().trim());
        String[] lines = new String[n];
        for (int i = 0; i < n; i++) {
            lines[i] = stdin.readLine();
        }

        ServerSocket serverSocket = new ServerSocket(0);
        int port = serverSocket.getLocalPort();

        Thread serverThread = new Thread(() -> {
            try (Socket client = serverSocket.accept();
                 BufferedReader in = new BufferedReader(new InputStreamReader(client.getInputStream()));
                 PrintWriter out = new PrintWriter(client.getOutputStream(), true)) {
                String line;
                while ((line = in.readLine()) != null) {
                    out.println(line);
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
                out.println(lines[i]);
                String echoed = in.readLine();
                if (i > 0) sb.append('\n');
                sb.append(echoed);
            }
        }
        System.out.println(sb);

        serverSocket.close();
        serverThread.join();
    }
}
