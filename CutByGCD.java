import java.util.Scanner;

public class CutByGCD {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        int t = sc.nextInt();

        while (t-- > 0) {
            long a = sc.nextLong();
            long b = sc.nextLong();

            if (a == b) {
                System.out.println("-1");
                continue;
            }

            long ans = Long.MAX_VALUE;
            long tempA = a;
            long tempB = b;

            for (long p = 2; p * p <= Math.max(tempA, tempB); p++) {
                if (tempA % p == 0 || tempB % p == 0) {
                    long pkA = 1;
                    while (tempA % p == 0) {
                        tempA /= p;
                        pkA *= p;
                    }

                    long pkB = 1;
                    while (tempB % p == 0) {
                        tempB /= p;
                        pkB *= p;
                    }

                    if (pkA != pkB) {
                        ans = Math.min(ans, Math.min(pkA, pkB) * p);
                    }
                }
            }

            if (tempA != tempB) {
                if (tempA > 1 && tempB > 1) {
                    ans = Math.min(ans, Math.min(tempA, tempB));
                } else {
                    ans = Math.min(ans, Math.max(tempA, tempB));
                }
            }

            System.out.println(ans);
        }
        
        sc.close();
    }
}
