import java.util.Scanner;
public class BlueCandiesOnly {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int t = in.nextInt();
        while(t-- > 0) {
            int n = in.nextInt();
            String s = in.next();
            String none = in.nextLine();
            
            int ops = 0;
            int current_r = 0;

            for(char ch : s.toCharArray()) {
                if (ch == 'R') {
                    current_r++;
                } else {
                    ops += (current_r + 1) / 2;
                    current_r = 0;
                }
            }

            ops += (current_r + 1) / 2;
            System.out.println(n - ops);
        }
        in.close();
    }
}
