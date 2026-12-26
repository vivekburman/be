import java.io.*;
import java.util.*;

public class Q07 {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        String expr = br.readLine().trim();

        StringBuilder output = new StringBuilder();
        Deque<Character> ops = new ArrayDeque<>();

        for (char c : expr.toCharArray()) {
            if (Character.isLetterOrDigit(c)) {
                output.append(c);
            } else if (c == '(') {
                ops.push(c);
            } else if (c == ')') {
                while (!ops.isEmpty() && ops.peek() != '(') {
                    output.append(ops.pop());
                }
                ops.pop();
            } else {
                while (!ops.isEmpty() && ops.peek() != '(' &&
                       (precedence(ops.peek()) > precedence(c) ||
                        (precedence(ops.peek()) == precedence(c) && c != '^'))) {
                    output.append(ops.pop());
                }
                ops.push(c);
            }
        }
        while (!ops.isEmpty()) {
            output.append(ops.pop());
        }
        System.out.println(output);
    }

    private static int precedence(char op) {
        switch (op) {
            case '^': return 3;
            case '*':
            case '/': return 2;
            case '+':
            case '-': return 1;
            default: return 0;
        }
    }
}
