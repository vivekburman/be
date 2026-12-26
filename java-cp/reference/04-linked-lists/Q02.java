import java.io.*;

public class Q02 {
    static class Node {
        int val;
        Node next;
        Node(int val) { this.val = val; }
    }

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StreamTokenizer st = new StreamTokenizer(br);
        st.nextToken();
        int n = (int) st.nval;
        Node head = null, tail = null;
        for (int i = 0; i < n; i++) {
            st.nextToken();
            Node node = new Node((int) st.nval);
            if (head == null) head = tail = node;
            else { tail.next = node; tail = node; }
        }

        Node slow = head, fast = head;
        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
        }
        System.out.println(slow.val);
    }
}
