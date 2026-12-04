
import java.util.Scanner;

public class LeftRotation {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int d = sc.nextInt();

        int[] arr = new int[n];

        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();uu,kxxrgefwdqs
        }

        d = d % n;

        for (int i = 0; i < n; i++) {

            int newIndex = (i + d) % n;

            System.out.print(arr[newIndex] + " ");
        }

        sc.close();
    }
}
