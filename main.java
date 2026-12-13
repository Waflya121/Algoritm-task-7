import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int k = sc.nextInt();

        LinkedQueue queue = new LinkedQueue();
        for (int i = 0; i < n; i++) {
            queue.enqueue(sc.nextInt());
        }

        queue.rotate(k);

        int[] result = queue.toArray();
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < result.length; i++) {
            if (i > 0) sb.append(' ');
            sb.append(result[i]);
        }
        System.out.println(sb.toString());

        sc.close();
    }
}
