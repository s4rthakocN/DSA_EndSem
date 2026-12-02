import java.util.*;

public class binaryNumbers {
    public static void main(String[] main) {
        Queue<String> q = new LinkedList<>();
        int n = 5;

        q.offer("1");
        for (int i = 1; i <= n; i++) {
            String s = q.poll();
            System.out.println(s);
            q.offer(s + "0");
            q.offer(s + "1");
        }
    }
}
