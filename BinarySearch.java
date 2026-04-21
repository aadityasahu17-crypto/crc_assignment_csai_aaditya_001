import java.util.Scanner;

public class BinarySearch {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int[] arr = new int[n];

        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        int a = sc.nextInt();
        int l = 0;
        int r = n - 1;
        int p = -1;

        while (l <= r) {
            int m = (l + r) / 2;
            if (arr[m] == a) {
                p = m;
                break;
            } else if (arr[m] < a) {
                l = m + 1;
            } else {
                r = m - 1;
            }
        }

        System.out.println(p);
        sc.close();
    }
}
