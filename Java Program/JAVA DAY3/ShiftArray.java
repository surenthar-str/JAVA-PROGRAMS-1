import java.util.Scanner;

public class ShiftArray {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int n = 5;
        int[] a = new int[n];
        int[] left = new int[n];
        int[] right = new int[n];

        System.out.println("Enter array elements:");
        for (int i = 0; i < n; i++) {
            a[i] = sc.nextInt();
        }

        System.out.print("Enter R: ");
        int r = sc.nextInt();

        r = r % n;

        // Left shift
        for (int i = 0; i < n; i++) {
            left[i] = a[(i + r) % n];
        }

        // Right shift
        for (int i = 0; i < n; i++) {
            right[i] = a[(i - r + n) % n];
        }

        System.out.print("Left shift: ");
        for (int i = 0; i < n; i++) {
            System.out.print(left[i] + " ");
        }

        System.out.println();

        System.out.print("Right shift: ");
        for (int i = 0; i < n; i++) {
            System.out.print(right[i] + " ");
        }
    }
}x