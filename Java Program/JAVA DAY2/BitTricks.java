public class BitTricks {

    static void swap(int a, int b) {
        System.out.println("Before swap: a = " + a + ", b = " + b);
        a = a ^ b;
        b = a ^ b;
        a = a ^ b;
        System.out.println("After swap:  a = " + a + ", b = " + b);
    }

    static boolean isPowerOfTwo(int n) {
        return n > 0 && (n & (n - 1)) == 0;
    }

    static int countSetBits(int n) {
        int count = 0;
        while (n != 0) {
            count += n & 1;
            n >>>= 1;
        }
        return count;
    }

    static boolean isOdd(int n) {
        return (n & 1) != 0;
    }

    static int multiplyBy8(int n) {
        return n << 3;
    }

    static int divideBy4(int n) {
        return n >> 2;
    }

    public static void main(String[] args) {
        swap(10, 20);

        int[] values = {1, 2, 7, 8, 10};
        for (int n : values) {
            System.out.println(n + ": power of 2? " + isPowerOfTwo(n)
                    + ", set bits = " + countSetBits(n)
                    + ", odd? " + isOdd(n));
        }

        System.out.println("6 multiplied by 8 = " + multiplyBy8(6));
        System.out.println("20 divided by 4 = " + divideBy4(20));

        int negative = -8;
        System.out.println("-8 >> 2  = " + (negative >> 2));
        System.out.println("-8 >>> 2 = " + (negative >>> 2));
    }
}
