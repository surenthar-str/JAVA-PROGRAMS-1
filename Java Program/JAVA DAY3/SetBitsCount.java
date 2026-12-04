import java.util.Scanner;

public class SetBitsCount {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Read n and k
        int n = sc.nextInt();
        int k = sc.nextInt();

        int count = 0;

        // Check all numbers from 0 to n-1
        for (int i = 0; i < n; i++) {

            // Count the set bits
            int setBits = Integer.bitCount(i);

            // Check whether set bits equal k
            if (setBits == k) {
                count++;
            }
        }

        System.out.println(count);

        sc.close();
    }
}