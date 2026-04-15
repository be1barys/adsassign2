import java.util.Scanner;

public class task2 {
    static class Node { int val; Node next; Node(int v) { val = v; } }

    public static boolean hasCycle(Node head) {
        Node slow = head, fast = head;
        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
            if (slow == fast) return true;
        }
        return false;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number of nodes: ");
        int n = sc.nextInt();
        System.out.print("Enter values: ");
        Node head = null, tail = null;
        Node[] nodes = new Node[n];
        for (int i = 0; i < n; i++) {
            nodes[i] = new Node(sc.nextInt());
            if (head == null) head = nodes[i];
            else tail.next = nodes[i];
            tail = nodes[i];
        }
        System.out.print("Create cycle? Enter cycle start index (-1 for no cycle): ");
        int idx = sc.nextInt();
        if (idx != -1) tail.next = nodes[idx];
        System.out.println("Has cycle: " + hasCycle(head));
    }
}