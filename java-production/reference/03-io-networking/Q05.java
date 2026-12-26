import java.io.*;
import java.net.*;
import java.nio.*;
import java.nio.channels.*;
import java.nio.charset.StandardCharsets;

public class Q05 {
    static void readFully(SocketChannel channel, ByteBuffer buffer) throws IOException {
        while (buffer.hasRemaining()) {
            if (channel.read(buffer) == -1) throw new EOFException();
        }
    }

    static String readMessage(SocketChannel channel) throws IOException {
        ByteBuffer lenBuf = ByteBuffer.allocate(4);
        readFully(channel, lenBuf);
        lenBuf.flip();
        int len = lenBuf.getInt();
        ByteBuffer msgBuf = ByteBuffer.allocate(len);
        readFully(channel, msgBuf);
        msgBuf.flip();
        byte[] bytes = new byte[len];
        msgBuf.get(bytes);
        return new String(bytes, StandardCharsets.UTF_8);
    }

    static void writeMessage(SocketChannel channel, String message) throws IOException {
        byte[] bytes = message.getBytes(StandardCharsets.UTF_8);
        ByteBuffer buf = ByteBuffer.allocate(4 + bytes.length);
        buf.putInt(bytes.length);
        buf.put(bytes);
        buf.flip();
        while (buf.hasRemaining()) {
            channel.write(buf);
        }
    }

    public static void main(String[] args) throws Exception {
        BufferedReader stdin = new BufferedReader(new InputStreamReader(System.in));
        int n = Integer.parseInt(stdin.readLine().trim());
        String[] lines = new String[n];
        for (int i = 0; i < n; i++) {
            lines[i] = stdin.readLine();
        }

        ServerSocketChannel serverChannel = ServerSocketChannel.open();
        serverChannel.bind(new InetSocketAddress("localhost", 0));
        int port = serverChannel.socket().getLocalPort();

        Thread serverThread = new Thread(() -> {
            try (SocketChannel client = serverChannel.accept()) {
                for (int i = 0; i < n; i++) {
                    writeMessage(client, readMessage(client));
                }
            } catch (IOException e) {
                // connection closed
            }
        });
        serverThread.start();

        StringBuilder sb = new StringBuilder();
        try (SocketChannel clientChannel = SocketChannel.open(new InetSocketAddress("localhost", port))) {
            for (int i = 0; i < n; i++) {
                writeMessage(clientChannel, lines[i]);
                String echoed = readMessage(clientChannel);
                if (i > 0) sb.append('\n');
                sb.append(echoed);
            }
        }
        System.out.println(sb);

        serverThread.join();
        serverChannel.close();
    }
}
