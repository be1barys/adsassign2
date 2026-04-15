import java.util.Scanner;

public class task6 {
    static class Node { int val; Node left, right; Node(int v) { val = v; } }

    public static Node insert(Node root, int val) {
        if (root == null) return new Node(val);
        if (val < root.val) root.left = insert(root.left, val);
        else root.right = insert(root.right, val);
        return root;
    }

    public static boolean isValid(Node node, Integer min, Integer max) {
        if (node == null) return true;
        if (min != null && node.val <= min) return false;
        if (max != null && node.val >= max) return false;
        return isValid(node.left, min, node.val) && isValid(node.right, node.val, max);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number of nodes: ");
        int n = sc.nextInt();
        System.out.print("Enter values: ");
        Node root = null;
        for (int i = 0; i < n; i++) root = insert(root, sc.nextInt());
        System.out.println("Is valid BST: " + isValid(root, null, null));
    }
}