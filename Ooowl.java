import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class Ooowl {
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
            int k = Integer.parseInt(st.nextToken());

            while (st == null || !st.hasMoreTokens()) {
                String line = br.readLine();
                if (line == null) break;
                st = new StringTokenizer(line);
            }
            String s = st.nextToken();

            int[] prefO = new int[n + 1];
            for (int i = 0; i < n; i++) {
                prefO[i + 1] = prefO[i] + (s.charAt(i) == 'o' ? 1 : 0);
            }

            int ans = 0;
            int lastW = -1;

            for (int j = 0; j < n; j++) {
                if (j >= 2) {
                    int costL = (s.charAt(j) == 'l') ? 0 : 1;

                    if (lastW >= 1) {
                        int rem = k - costL;
                        if (rem >= 0) {
                            int prefixLen = lastW; // s[0 .. lastW - 1]
                            int totalO = Math.min(prefixLen, prefO[prefixLen] + rem);
                            if (totalO >= 1) {
                                ans = Math.max(ans, totalO + 2);
                            }
                        }
                    }
                    
                    int costW = (s.charAt(j - 1) == 'w') ? 0 : 1;
                    int rem = k - costL - costW;
                    if (rem >= 0) {
                        int prefixLen = j - 1; 
                        int totalO = Math.min(prefixLen, prefO[prefixLen] + rem);
                        if (totalO >= 1) {
                            ans = Math.max(ans, totalO + 2);
                        }
                    }
                }

                if (s.charAt(j) == 'w') {
                    lastW = j;
                }
            }

            out.append(ans).append('\n');
        }

        System.out.print(out.toString());
    }
}