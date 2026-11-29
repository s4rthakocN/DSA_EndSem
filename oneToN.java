import java.util.*;

public class oneToN {
    public static void p (int n, int N) {
        if (n == N) {
            System.out.println(N);
            return;
        }
        System.out.println(n);
        n++;
        p(n, N);
    }
    public static void main(String[] args) {
        int n = 1;
        int N = 5;

        p(n, N);

    }
}
