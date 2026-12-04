import java.util.Scanner;

public class RankCuts {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Number of students visited
        int n = sc.nextInt();

        // Read first rank
        int previousRank = sc.nextInt();

        // Count rank cuts
        int count = 0;

        // Read remaining ranks
        for (int i = 1; i < n; i++) {

            int currentRank = sc.nextInt();

            // Check whether current rank is less
            // than previous rank
            if (currentRank < previousRank) {
                count++;
            }

            // Update previous rank
            previousRank = currentRank;
        }

        System.out.println(count);

        sc.close();
    }
}