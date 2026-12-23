import java.util.Scanner;

public class MinimumDifference {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        if (!sc.hasNextInt()) {
            sc.close();
            return;
        }

        int t = sc.nextInt();
        StringBuilder out = new StringBuilder();

        for (int tc = 0; tc < t; tc++) {
            int n = sc.nextInt();
            long s = sc.nextLong();

            long minSum = (long) n * (n + 1) / 2;
            if (s < minSum) {
                out.append("-1\n");
                continue;
            }

            long rem = s - minSum;
            long q = rem / n;
            int m = (int) (rem % n);

            long[] ans = new long[n];
            for (int i = 0; i < n; i++) {
                ans[i] = (i + 1) + q;
                if (i >= n - m) {
                    ans[i]++;
                }
            }

            for (int i = 0; i < n; i++) {
                out.append(ans[i]);
                if (i + 1 < n) {
                    out.append(' ');
                }
            }
            out.append('\n');
        }

        System.out.print(out.toString());
        sc.close();
    }
}
