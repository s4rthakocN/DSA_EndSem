import java.util.*;

public class towerOfHanoi {
    public static void h(int n, int start, int end) {
        if (n == 1) {
            pm(start, end);
        }
        else {
            int other = 6 - (start + end);
            h (n - 1, start, other);
            pm(start, end);
            h (n - 1, other, end);
        }
    }

    public static void pm(int start, int end) {
        System.out.println(start + "->" + end);
    }
    public static void main(String[] args) {
        int n = 3;
        h(n,1,3);
    }
}
