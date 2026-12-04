public class Binary{
    public static void main(String args[]){

}
}




































import java.util.Scanner;

class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter first binary number: ");
        int a = sc.nextInt();

        System.out.print("Enter second binary number: ");
        int b = sc.nextInt();

        int sum = 0, base = 1;

        // Binary addition
        while (a > 0 || b > 0) {
            int digit = (a % 10) + (b % 10);
            sum += digit * base;
            a /= 10;
            b /= 10;
            base *= 2;
        }

        // Convert binary sum to decimal
        int decimal = 0, power = 1;

        while (sum > 0) {
            decimal += (sum % 10) * power;
            sum /= 10;
            power *= 2;
        }

        // Convert decimal to octal
        int octal = 0;
        power = 1;

        while (decimal > 0) {
            octal += (decimal % 8) * power;
            decimal /= 8;
            power *= 10;
        }

        System.out.println("Octal Result: " + octal);

        sc.close();
    }
}
