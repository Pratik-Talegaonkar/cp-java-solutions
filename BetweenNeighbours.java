import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;
import java.util.TreeSet;

public class BetweenNeighbours {
    static boolean between(int x, int u, int v) {
        return (u <= x && x <= v) || (v <= x && x <= u);
    }

    static int findCrossing(int[] a, int L, int R, int x) {
        while (R - L > 1) {
            int M = (L + R) >>> 1;
            if (between(x, a[L], a[M])) {
                R = M;
            } else {
                L = M;
            }
        }
        return L;
    }

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringBuilder out = new StringBuilder();
        StringTokenizer st = null;

        int t = Integer.parseInt(br.readLine().trim());
        while (t-- > 0) {
            while (st == null || !st.hasMoreTokens()) {
                st = new StringTokenizer(br.readLine());
            }
            int n = Integer.parseInt(st.nextToken());
            int q = Integer.parseInt(st.nextToken());

            int[] a = new int[n + 1];
            TreeSet<Integer> set = new TreeSet<>((i, j) -> {
                if (a[i] != a[j]) return Integer.compare(a[i], a[j]);
                return Integer.compare(i, j);
            });

            for (int i = 1; i <= n; i++) {
                while (st == null || !st.hasMoreTokens()) {
                    st = new StringTokenizer(br.readLine());
                }
                a[i] = Integer.parseInt(st.nextToken());
                set.add(i);
            }

            while (q-- > 0) {
                while (st == null || !st.hasMoreTokens()) {
                    st = new StringTokenizer(br.readLine());
                }
                int type = Integer.parseInt(st.nextToken());
                if (type == 1) {
                    int p = Integer.parseInt(st.nextToken());
                    int v = Integer.parseInt(st.nextToken());
                    set.remove(p);
                    a[p] = v;
                    set.add(p);
                } else {
                    int x = Integer.parseInt(st.nextToken());
                    if (between(x, a[1], a[n])) {
                        out.append(findCrossing(a, 1, n, x)).append('\n');
                    } else if (x > Math.max(a[1], a[n])) {
                        int maxIdx = set.last();
                        if (a[maxIdx] >= x) {
                            out.append(findCrossing(a, 1, maxIdx, x)).append('\n');
                        } else {
                            out.append("-1\n");
                        }
                    } else {
                        int minIdx = set.first();
                        if (a[minIdx] <= x) {
                            out.append(findCrossing(a, 1, minIdx, x)).append('\n');
                        } else {
                            out.append("-1\n");
                        }
                    }
                }
            }
        }
        System.out.print(out);
    }
}
