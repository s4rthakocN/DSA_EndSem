import java.util.*;

public class permutations {
    public static void swap(char[]a, int i, int j) {
        char temp = a[i];
        a[i] = a[j];
        a[j] = temp;
    }
    public static void perm(char[] a, int i) {
        if (i == a.length) {
            System.out.println(a);
            return;
        }
        for (int j = i; j < a.length; j++) {
            swap(a, i, j);
            perm(a, i + 1);
            swap(a, i, j);
        }
    }
    public static void main(String[] args) {
    }
}
