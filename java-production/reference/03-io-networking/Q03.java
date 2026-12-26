import java.io.*;
import java.net.*;

public class Q03 {
    public static void main(String[] args) throws Exception {
        BufferedReader stdin = new BufferedReader(new InputStreamReader(System.in));
        int k = Integer.parseInt(stdin.readLine().trim());
        String[] messages = new String[k];
        for (int i = 0; i < k; i++) {
            messages[i] = stdin.readLine();
        }

        ServerSocket serverSocket = new ServerSocket(0);
        int port = serverSocket.getLocalPort();

        Thread acceptorThread = new Thread(() -> {
            int accepted = 0;
            while (accepted < k) {
                try {
                    Socket client = serverSocket.accept();
                    accepted++;
                    Thread handler = new Thread(() -> {
                        try (client;
                             BufferedReader in = new BufferedReader(new InputStreamReader(client.getInputStream()));
                             PrintWriter out = new PrintWriter(client.getOutputStream(), true)) {
                            out.println(in.readLine());
                        } catch (IOException e) {
                            // ignore
                        }
                    });
                    handler.start();
                } catch (IOException e) {
                    break;
                }
            }
        });
        acceptorThread.start();

        String[] results = new String[k];
        Thread[] clientThreads = new Thread[k];
        for (int i = 0; i < k; i++) {
            final int idx = i;
            clientThreads[i] = new Thread(() -> {
                try (Socket socket = new Socket("localhost", port);
                     PrintWriter out = new PrintWriter(socket.getOutputStream(), true);
                     BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()))) {
                    out.println(messages[idx]);
                    results[idx] = in.readLine();
                } catch (IOException e) {
                    results[idx] = "ERROR";
                }
            });
            clientThreads[i].start();
        }
        for (Thread t : clientThreads) t.join();
        acceptorThread.join();
        serverSocket.close();

        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < k; i++) {
            if (i > 0) sb.append('\n');
            sb.append(results[i]);
        }
        System.out.println(sb);
    }
}
