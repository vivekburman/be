import java.io.*;
import java.net.*;

public class Q06 {
    public static void main(String[] args) throws Exception {
        BufferedReader stdin = new BufferedReader(new InputStreamReader(System.in));
        int n = Integer.parseInt(stdin.readLine().trim());
        String[] messages = new String[n];
        for (int i = 0; i < n; i++) {
            messages[i] = stdin.readLine();
        }

        ServerSocket serverSocket = new ServerSocket(0);
        int port = serverSocket.getLocalPort();

        Thread serverThread = new Thread(() -> {
            for (int i = 0; i < n; i++) {
                try (Socket client = serverSocket.accept();
                     BufferedReader in = new BufferedReader(new InputStreamReader(client.getInputStream()));
                     PrintWriter out = new PrintWriter(client.getOutputStream(), true)) {
                    out.println(in.readLine());
                } catch (IOException e) {
                    break;
                }
            }
        });
        serverThread.start();

        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < n; i++) {
            try (Socket socket = new Socket("localhost", port);
                 PrintWriter out = new PrintWriter(socket.getOutputStream(), true);
                 BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()))) {
                out.println(messages[i]);
                String echoed = in.readLine();
                if (i > 0) sb.append('\n');
                sb.append(echoed);
            }
        }
        System.out.println(sb);

        serverThread.join();
        serverSocket.close();
    }
}
