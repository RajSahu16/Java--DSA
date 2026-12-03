// import java.util.*;

// public class CountSubarray {
//     public static void Count() {
//         Scanner sc = new Scanner(System.in);
//         int n = sc.nextInt();
//         int count = n;
//         int a[] = new int[n];
//         for (int i = 0; i < n; i++) {
//             a[i] = sc.nextInt();
//         }
//         int len = 1;
//         for (int i = 1; i < n; i++) {
//             if (a[i] > a[i - 1]) {
//                 len++;
//             } else {
//                 len = 1;
//             }
//             count += len - 1;
//         }
//         System.out.println(count);
//     }

//     public static void main(String[] args) {
//         Count();
//     }
// }

import java.util.*;

public class CountSubarray {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int t = sc.nextInt();

        while (t-- > 0) {
            int n = sc.nextInt();
            int a[] = new int[n];

            for (int i = 0; i < n; i++) {
                a[i] = sc.nextInt();
            }

            int count = n;
            int len = 1;

            for (int i = 1; i < n; i++) {
                if (a[i] > a[i - 1]) {
                    len++;
                } else {
                    len = 1;
                }

                count += len - 1;
            }

            System.out.println(count);
        }
    }
}
