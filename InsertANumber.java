import java.util.Scanner;
public class InsertANumber {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int t = in.nextInt();
        while(t-- > 0) {
            int n = in.nextInt();
            long x = in.nextLong();
            int[] a = new int[n];
            for(int i = 0 ; i < n ; i++) {
                a[i] = in.nextInt();
            }
            for (int i = 1; i <= n; i++) {
                long maxCost = 0;
                
                for (int pos = 0; pos <= i; pos++) {
                    long currentCost = 0;
                    long currentMax = 0;
                    
                    for (int j = 0; j < pos; j++) {
                        currentMax = Math.max(currentMax, a[j]);
                        currentCost += currentMax;
                    }
                    
                    currentMax = Math.max(currentMax, x);
                    currentCost += currentMax;
                    
                    for (int j = pos; j < i; j++) {
                        currentMax = Math.max(currentMax, a[j]);
                        currentCost += currentMax;
                    }
                    
                    maxCost = Math.max(maxCost, currentCost);
                }
                
                System.out.println((maxCost) + (i == n ? "" : " "));
            }
        }
        in.close();
    }
}
