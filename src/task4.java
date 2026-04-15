import java.util.LinkedList;
import java.util.Queue;
import java.util.Scanner;

public class task4 {
    public static void generate(int n) {
        Queue<String> queue = new LinkedList<>();
        queue.add("1");
        for (int i = 0; i < n; i++) {
            String curr = queue.poll();
            System.out.print(curr + " ");
            queue.add(curr + "0");
            queue.add(curr + "1");
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter N: ");
        int n = sc.nextInt();
        System.out.print("Binary numbers: ");
        generate(n);
    }
}