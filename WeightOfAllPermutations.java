import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.Random;
import java.util.StringTokenizer;

public class WeightOfAllPermutations {
    static final int MOD = 998244353;
    static final int MAXN = 300005;
    static long[] fact = new long[MAXN];

    static void precompute() {
        fact[0] = 1;
        for (int i = 1; i < MAXN; i++) {
            fact[i] = (fact[i - 1] * i) % MOD;
        }
    }

    static void shuffleArray(int[] arr) {
        Random rnd = new Random();
        for (int i = arr.length - 1; i > 0; i--) {
            int index = rnd.nextInt(i + 1);
            int temp = arr[index];
            arr[index] = arr[i];
            arr[i] = temp;
        }
    }

    public static void main(String[] args) throws IOException {
        precompute();
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        
        if (!st.hasMoreTokens()) return;
        int t = Integer.parseInt(st.nextToken());
        StringBuilder out = new StringBuilder();

        while (t-- > 0) {
            while (!st.hasMoreTokens()) {
                st = new StringTokenizer(br.readLine());
            }
            int n = Integer.parseInt(st.nextToken());
            int[] a = new int[n];

            for (int i = 0; i < n; i++) {
                while (!st.hasMoreTokens()) {
                    st = new StringTokenizer(br.readLine());
                }
                a[i] = Integer.parseInt(st.nextToken());
            }

            if (n == 1) {
                out.append(1).append('\n');
                continue;
            }

            shuffleArray(a);
            Arrays.sort(a);

            long equalPairs = 0;
            for (int i = 0; i < n; ) {
                int j = i;
                while (j < n && a[j] == a[i]) {
                    j++;
                }
                long cnt = j - i;
                equalPairs = (equalPairs + cnt * (cnt - 1)) % MOD;
                i = j;
            }

            long totalPairs = (1L * n * (n - 1)) % MOD;
            long diffPairs = (totalPairs - equalPairs + MOD) % MOD;

            long ans = (fact[n] + fact[n - 1] * diffPairs) % MOD;
            out.append(ans).append('\n');
        }
        System.out.print(out);
    }
}