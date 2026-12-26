import java.io.*;
import java.util.*;

public class Q06 {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int n = Integer.parseInt(br.readLine().trim());
        StringBuilder rest = new StringBuilder();
        String line;
        while ((line = br.readLine()) != null) {
            rest.append(line).append(' ');
        }
        String[] tokens = rest.toString().trim().split("\\s+");

        Deque<Integer> stack = new ArrayDeque<>();
        for (int i = 0; i < n; i++) {
            String token = tokens[i];
            switch (token) {
                case "+":
                case "-":
                case "*":
                case "/": {
                    int b = stack.pop();
                    int a = stack.pop();
                    int result;
                    switch (token) {
                        case "+": result = a + b; break;
                        case "-": result = a - b; break;
                        case "*": result = a * b; break;
                        default: result = a / b;
                    }
                    stack.push(result);
                    break;
                }
                default:
                    stack.push(Integer.parseInt(token));
            }
        }
        System.out.println(stack.pop());
    }
}
