import java.util.Scanner;

public class AsForMeILikeMyselfVeryMuch {
    static final long MOD = 998244353L;

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int t = sc.nextInt();
        while (t-- > 0) {
            int n = sc.nextInt();
            long m = sc.nextLong();

            long[] zh = new long[n];
            for (int i = 0; i < n; i++) {
                zh[i] = sc.nextLong();
            }

            long rq = 1;
            for (int i = 0; i < n; i++) {
                long k = i + 1;
                long choices = Math.min(k, m - zh[i] + 1);
                rq = (rq * (choices % MOD)) % MOD;
            }

            System.out.println(rq);
        }
        sc.close();
    }
}
