import java.util.Scanner;

public class TheLastPiece {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
    
        int t = sc.nextInt();
        StringBuilder out = new StringBuilder();

        while(t-- > 0) {
            String s = sc.next();
            if (s.charAt(s.length() - 1) == 'L') {
                out.append("-1\n");
                continue;
            }

            long ans = 1L;
            for (int i = s.length() - 1; i >= 0; i--) {
                if (s.charAt(i) == 'S') {
                    ans = 2L * ans + 1L;
                } else {
                    ans = ans + 1L;
                }
            }
            out.append(ans).append('\n');
        }

        System.out.print(out.toString());
        sc.close();
    }
}