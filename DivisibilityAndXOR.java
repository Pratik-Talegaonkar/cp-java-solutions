
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;
public class DivisibilityAndXOR {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        String firstLine = br.readLine();
        if (firstLine == null) return;

        int t = Integer.parseInt(firstLine.trim());
        StringBuilder out = new StringBuilder();

        while (t-- > 0) {
            StringTokenizer st = new StringTokenizer(br.readLine());
            int n = Integer.parseInt(st.nextToken());
            int k = Integer.parseInt(st.nextToken());

            if (k > n + 1) {
                out.append("NO\n");
            } else {
                out.append("YES\n");
                out.append(n + 1).append('\n');
                out.append(1);
                for (int i = 0; i < n; i++) {
                    long val = 3L << i;
                    out.append(' ').append(val);
                }
                out.append('\n');
            }
        }

        System.out.print(out);
    }
}