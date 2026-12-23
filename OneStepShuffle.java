import java.util.Scanner;

public class OneStepShuffle {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        StringBuilder out = new StringBuilder();
        final long INF = Long.MAX_VALUE / 4;

        for (int tc = 0; tc < t; tc++) {
            int n = sc.nextInt();
            long[] a = new long[n + 1];
            for (int i = 1; i <= n; i++) {
                a[i] = sc.nextLong();
            }

            long[] dp0 = new long[n + 1];
            long[] dp1 = new long[n + 1];

            dp0[1] = 0;
            dp1[1] = INF;

            for (int i = 2; i <= n; i++) {
                long stayFromStay = dp0[i - 1] + Math.abs(a[i - 1] - a[i]);
                long stayFromSwap = (i >= 3) ? dp1[i - 1] + Math.abs(a[i - 2] - a[i]) : INF;
                dp0[i] = Math.min(stayFromStay, stayFromSwap);

                long internalDiff = Math.abs(a[i] - a[i - 1]);
                if (i == 2) {
                    dp1[i] = internalDiff;
                } else {
                    long swapFromStay = dp0[i - 2] + Math.abs(a[i - 2] - a[i]) + internalDiff;
                    long swapFromSwap = (i >= 4) ? dp1[i - 2] + Math.abs(a[i - 3] - a[i]) + internalDiff : INF;
                    dp1[i] = Math.min(swapFromStay, swapFromSwap);
                }
            }

            out.append(Math.min(dp0[n], dp1[n])).append('\n');
        }

        System.out.print(out.toString());
        sc.close();
    }
}
