
import java.util.*;

public class Fibonacci {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        int a = 0;
        int b = 1;

        if (n <= 1) {
            System.out.println(0);
            return;
        }

        for (int i = 2; i < n; i++) {
            int c = a + b;
            a = b;
            b = c;
        }

        System.out.println(b);
    }
}
