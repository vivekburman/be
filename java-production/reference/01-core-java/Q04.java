import java.io.*;

class TransactionLog implements AutoCloseable {
    public void close() {
        System.out.println("LOG_CLOSED");
    }
}

class InsufficientFundsException extends Exception {
    InsufficientFundsException(String msg) {
        super(msg);
    }
}

public class Q04 {
    static double withdraw(double balance, double amount) throws InsufficientFundsException {
        try (TransactionLog log = new TransactionLog()) {
            if (amount > balance) {
                throw new InsufficientFundsException("insufficient funds");
            }
            return balance - amount;
        }
    }

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        double balance = Double.parseDouble(br.readLine().trim());
        int n = Integer.parseInt(br.readLine().trim());
        String[] parts = br.readLine().trim().split("\\s+");

        for (int i = 0; i < n; i++) {
            double amount = Double.parseDouble(parts[i]);
            try {
                balance = withdraw(balance, amount);
                System.out.printf("OK %.2f%n", balance);
            } catch (InsufficientFundsException e) {
                System.out.println("FAIL " + e.getMessage());
            }
        }
    }
}
