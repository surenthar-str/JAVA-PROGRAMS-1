public class OverloadedCalculator {

    static class Calculator {
        int add(int a, int b) {
            System.out.println("add(int, int) selected");
            return a + b;
        }

        double add(double a, double b) {
            System.out.println("add(double, double) selected");
            return a + b;
        }

        double add(int a, double b) {
            System.out.println("add(int, double) selected");
            return a + b;
        }

        int add(int a, int b, int c) {
            System.out.println("add(int, int, int) selected");
            return a + b + c;
        }

        int add(int... numbers) {
            System.out.println("add(int...) selected");
            int total = 0;
            for (int number : numbers) total += number;
            return total;
        }

        double area(double radius) {
            System.out.println("Circle area selected");
            return Math.PI * radius * radius;
        }

        double area(double length, double width) {
            System.out.println("Rectangle area selected");
            return length * width;
        }

        double area(double base, double height, boolean triangle) {
            System.out.println("Triangle area selected");
            return 0.5 * base * height;
        }
    }

    public static void main(String[] args) {
        Calculator calculator = new Calculator();

        System.out.println("Two ints: " + calculator.add(5, 10));
        System.out.println("Two doubles: " + calculator.add(2.5, 3.5));
        System.out.println("Int and double: " + calculator.add(5, 2.5));
        System.out.println("Three values: " + calculator.add(1, 2, 3));
        System.out.println("No values: " + calculator.add());

        System.out.println("Tricky call add(5, 10L): " + calculator.add(5, 10L));

        System.out.println("Tricky call add('a', 1): " + calculator.add('a', 1));

        System.out.println("Circle area: " + calculator.area(5));
        System.out.println("Rectangle area: " + calculator.area(5, 4));
        System.out.println("Triangle area: " + calculator.area(5, 4, true));
    }
}
