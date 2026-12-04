import java.util.Scanner;

class PowerSeries {

    int x, n;
    PowerSeries() {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the value of x: ");
        x = sc.nextInt();

        System.out.print("Enter the value of n: ");
        n = sc.nextInt();
    }

    public static void main(String[] args) {

        PowerSeries obj = new PowerSeries();

        int power = 1;

        for (int i = 1; i <= obj.n; i++) {

            power = power * obj.x;

            System.out.print(power + " ");
        }
    }
}