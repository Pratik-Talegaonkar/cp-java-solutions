import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class StickyKey {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        String firstLine = br.readLine();
        if (firstLine == null) return;
        
        int t = Integer.parseInt(firstLine.trim());
        StringBuilder out = new StringBuilder();
        
        while (t-- > 0) {
            int n = Integer.parseInt(br.readLine().trim());
            String s = br.readLine().trim();
            
            int ans = 0;
            int i = 0;
            while (i < n + 1) {
                int j = i;
                while (j < n + 1 && s.charAt(j) == s.charAt(i)) {
                    j++;
                }
                if (j - i >= 2) {
                    ans++;
                }
                i = j;
            }
            
            out.append(ans).append('\n');
        }
        
        System.out.print(out);
    }
}
