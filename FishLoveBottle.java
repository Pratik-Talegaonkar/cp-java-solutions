import java.util.Scanner;

public class FishLoveBottle {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        if (sc.hasNextInt()) {
            int t = sc.nextInt();
            while (t-- > 0) {
                long n = sc.nextLong();
                long m = sc.nextLong();
                long l1 = sc.nextLong();
                long r1 = sc.nextLong();
                long l2 = sc.nextLong();
                long r2 = sc.nextLong();

                String ans;
                if (n <= l1) {
                    ans = "Cat";
                } else if (l1 < l2) {
                    ans = "Fish";
                } else if (l1 > l2) {
                    ans = "Cat";
                } else {
                    // l1 == l2: check n - l1 - 1 >= m to prevent long overflow
                    if (n - l1 - 1 >= m) {
                        ans = "Fish";
                    } else {
                        ans = "Cat";
                    }
                }

                System.out.println(ans);
            }
        }
        
        sc.close();
    }
}
