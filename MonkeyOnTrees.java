import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class MonkeyOnTrees {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = null;

        String first = br.readLine();
        if (first == null) return;
        int t = Integer.parseInt(first.trim());

        StringBuilder out = new StringBuilder();

        for (int tc = 0; tc < t; tc++) {
            while (st == null || !st.hasMoreTokens()) {
                String line = br.readLine();
                if (line == null) break;
                st = new StringTokenizer(line);
            }
            int n = Integer.parseInt(st.nextToken());

            long[] a = new long[n];
            for (int i = 0; i < n; i++) {
                while (st == null || !st.hasMoreTokens()) {
                    String line = br.readLine();
                    if (line == null) break;
                    st = new StringTokenizer(line);
                }
                long x = Long.parseLong(st.nextToken());
                long h = Long.parseLong(st.nextToken());
                a[i] = x + h;
            }

            long diff = a[n - 1] - a[0];

            if (diff <= 0) {
                out.append("0\n");
                continue;
            }

            if (diff == 1) {
                out.append("1\n");
                continue;
            }

            if (diff > n - 1) {
                out.append("-1\n");
                continue;
            }

            int r = (int) diff;
            int need = 1;

            for (int i = 1; i < n - 1 && need < r; i++) {
                if (a[i] - a[0] == need) {
                    need++;
                }
            }

            if (need == r) {
                out.append(r).append('\n');
            } else {
                out.append("-1\n");
            }
        }

        System.out.print(out.toString());
    }
}
