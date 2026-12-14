import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.StringTokenizer;

public class SuitablePairs {
    static BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
    static StringTokenizer st;

    static String next() throws IOException {
        while (st == null || !st.hasMoreTokens()) {
            String line = br.readLine();
            if (line == null) return null;
            st = new StringTokenizer(line);
        }
        return st.nextToken();
    }

    public static void main(String[] args) throws IOException {
        String first = next();
        if (first == null) return;

        int t = Integer.parseInt(first);
        StringBuilder out = new StringBuilder();

        while (t-- > 0) {
            int n = Integer.parseInt(next());
            int[] a = new int[n];
            int[] sorted = new int[n];
            for (int i = 0; i < n; i++) {
                a[i] = Integer.parseInt(next());
                sorted[i] = a[i];
            }

            Arrays.sort(sorted);
            for (int i = 0; i < n; i++) {
                a[i] = Arrays.binarySearch(sorted, a[i]);
            }

            boolean[] inWindow = new boolean[n];
            int[] freq = new int[n]; 
            long ans = 0;
            int L = 0;

            for (int j = 0; j < n; j++) {
                ans += freq[a[j]];

                while (inWindow[a[j]]) {
                    if (L > 0) {
                        freq[a[L - 1]]--;
                    }
                    inWindow[a[L]] = false;
                    L++;
                }

                inWindow[a[j]] = true;
                freq[a[j]]++;
            }

            out.append(ans).append('\n');
        }

        System.out.print(out);
    }
}
