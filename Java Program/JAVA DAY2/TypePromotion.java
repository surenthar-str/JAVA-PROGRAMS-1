public class TypePromotion {

    static void showType(Object value) {
        System.out.println(value.getClass().getSimpleName());
    }

    public static void main(String[] args) {
        byte a = 10;
        byte b = 20;
        int byteResult = a + b;
        System.out.println("byte + byte = " + byteResult);
        System.out.print("Result type: ");
        showType(byteResult);

        char letter = 'A';
        int charResult = letter + 5;
        System.out.println("\nchar + int = " + charResult);
        System.out.print("Result type: ");
        showType(charResult);

        int x = 3;
        x *= 2.5;
        System.out.println("\nAfter x *= 2.5, x = " + x);

        System.out.println("\nInteger division: 10 / 3 = " + (10 / 3));
        System.out.println("Floating-point division: 10.0 / 3 = " + (10.0 / 3));

        int largeNumber = 16777217;
        float converted = largeNumber;
        System.out.println("\nOriginal int = " + largeNumber);
        System.out.println("After converting to float = " + converted);
        System.out.println("The float value cannot represent every large int exactly.");
    }
}
