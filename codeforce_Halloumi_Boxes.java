//Link of the question :- https://codeforces.com/problemset/problem/1903/A
import java.util.*;

public class codeforce_Halloumi_Boxes {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();

        while (t-- > 0) {
            int n = sc.nextInt();
            int k = sc.nextInt();

            int[] a = new int[n];
            for (int i = 0; i < n; i++) {
                a[i] = sc.nextInt();
            }

            if (isSorted(a)) {
                System.out.println("YES");
            } else if (k == 1) {
                System.out.println("NO");
            } else {
                System.out.println("YES");
            }
        }
    }

    static boolean isSorted(int[] a) {
        for (int i = 1; i < a.length; i++) {
            if (a[i] < a[i - 1]) {
                return false;
            }
        }
        return true;
    }
}
