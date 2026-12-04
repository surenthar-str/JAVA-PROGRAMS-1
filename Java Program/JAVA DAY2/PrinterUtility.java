public class PrinterUtility {

    static class Printer {
        void print(int value) {
            System.out.println("print(int): " + value);
        }

        void print(long value) {
            System.out.println("print(long): " + value);
        }

        void print(double value) {
            System.out.println("print(double): " + value);
        }

        void print(char value) {
            System.out.println("print(char): " + value);
        }

        void print(String value) {
            System.out.println("print(String): " + value);
        }

        void print(int[] values) {
            System.out.println("print(int[]): " + java.util.Arrays.toString(values));
        }

        void print(Object value) {
            System.out.println("print(Object): " + value);
        }

        void print(String... values) {
            System.out.println("print(String...): "
                    + java.util.Arrays.toString(values));
        }
    }

    public static void main(String[] args) {
        Printer printer = new Printer();

        printer.print(10);
        printer.print(10L);
        printer.print(10.5);
        printer.print('A');
        printer.print("Hello");
        printer.print(new int[]{1, 2, 3});

        short s = 5;
        byte b = 6;
        float f = 7.5f;
        printer.print(s);
        printer.print(b);
        printer.print(f);

        Integer boxedInt = 25;
        Character boxedChar = 'B';
        printer.print((Object) boxedInt);
        printer.print((Object) boxedChar);

        printer.print((String) null);
        printer.print((int[]) null);

        printer.print("a", "b");
        printer.print(new String[]{"a", "b"});
    }
}
