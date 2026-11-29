import java.util.*;

public class NtoOne {
    public static void p(int n, int N) {
        if (N == n) {
            System.out.println(n);
            return;
        }
        System.out.println(N);
        N--;
        p(n, N);
    }

    public static void main(String[] args) {
        int n = 1;
        int N = 5;

        p(n, N);
    }
}
