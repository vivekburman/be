import java.io.*;
import java.nio.*;
import java.nio.channels.*;
import java.nio.file.*;

public class Q01 {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        String s = br.readLine();

        Path tempFile = Files.createTempFile("q01", ".txt");
        byte[] bytes = s.getBytes();

        try (FileChannel writeChannel = FileChannel.open(tempFile, StandardOpenOption.WRITE)) {
            ByteBuffer writeBuffer = ByteBuffer.allocate(bytes.length);
            writeBuffer.put(bytes);
            writeBuffer.flip();
            while (writeBuffer.hasRemaining()) {
                writeChannel.write(writeBuffer);
            }
        }

        String result;
        try (FileChannel readChannel = FileChannel.open(tempFile, StandardOpenOption.READ)) {
            ByteBuffer readBuffer = ByteBuffer.allocate(bytes.length);
            while (readBuffer.hasRemaining() && readChannel.read(readBuffer) != -1) {
                // keep reading until the buffer is full or EOF
            }
            readBuffer.flip();
            byte[] readBytes = new byte[readBuffer.remaining()];
            readBuffer.get(readBytes);
            result = new String(readBytes);
        }

        Files.deleteIfExists(tempFile);
        System.out.println(result);
    }
}
