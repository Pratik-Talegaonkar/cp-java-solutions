import java.util.Scanner;

public class TiredKnights {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();

        while (t-- > 0) {
            int n = sc.nextInt();
            long[] a = new long[n];
            for (int i = 0; i < n; i++) {
                a[i] = sc.nextLong();
            }

            long[][] dp = new long[n][n];
            long negInf = (long) -2e18;

            for (int i = 0; i < n; i++) {
                dp[i][i] = a[i];
            }

            for (int len = 2; len <= n; len++) {
                for (int l = 0; l <= n - len; l++) {
                    int r = l + len - 1;
                    dp[l][r] = negInf;
                    for (int k = l; k < r; k++) {
                        long winner = Math.max(dp[l][k], dp[k + 1][r]) - 1;
                        dp[l][r] = Math.max(dp[l][r], winner);
                    }
                }
            }

            System.out.println(dp[0][n - 1]);
        }

        sc.close();
    }
}
