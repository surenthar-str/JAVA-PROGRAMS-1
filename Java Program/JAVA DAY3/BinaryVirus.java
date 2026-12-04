import java.util.Scanner;

public class BinaryVirus {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Number of values
        int N = sc.nextInt();

        // Read the values and store in array
        int[] arr = new int[N];

        for (int i = 0; i < N; i++) {
            arr[i] = sc.nextInt();
        }

        // Number of binary digits to remove
        int spikes = sc.nextInt();

        // Remove the rightmost bits
        for (int i = 0; i < N; i++) {
            int result = arr[i] >> spikes;

            System.out.print(result);

            if (i < N - 1) {
                System.out.print(" ");
            }
        }

        sc.close();
    }
}