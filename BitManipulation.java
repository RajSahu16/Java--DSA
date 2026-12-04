public class BitManipulation {
    // Q1= Check if a number is Odd or Even
    public static void oddOreven(int n) {
        int bitMask = 1;
        if ((n & bitMask) == 0) {
            System.out.println("Even number");
        } else {
            System.out.println("odd number");
        }
    }

    public static int getIthBit(int n, int i) {
        int bitMask = 1 << i;
        if ((n & bitMask) == 0) {
            return 0;
        } else {
            return 1;
        }
    }

    public static int setIthBith(int n, int i) {
        int bitMask = 1 << i;
        return n | bitMask;
    }

    public static int clearIthBit(int n, int i) {
        int bitmask = ~(1 << i);

        return n & bitmask;
    }

    public static void main(String[] args) {
        System.out.println(11 << 1);
        System.out.println(clearIthBit(10, 1));
    }
}
