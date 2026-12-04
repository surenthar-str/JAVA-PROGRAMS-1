
import java.util.Scanner;

public class SockMerchant {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Get number of socks
        System.out.println("Enter number of socks:");
        int n = sc.nextInt();

        // Create array
        int[] arr = new int[n];

        // Get sock colors
        System.out.println("Enter sock colors:");

        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        int pairs = 0;

        // Count matching pairs
        for (int i = 0; i < n; i++) {

            if (arr[i] != -1) {

                int count = 0;
                int color = arr[i];

                for (int j = i; j < n; j++) {

                    if (arr[j] == color) {
                        count++;
                        arr[j] = -1;
                    }
                }

                pairs = pairs + (count / 2);
            }
        }

        // Display result
        System.out.println("Total matching pairs: " + pairs);

        sc.close();
    }
}
