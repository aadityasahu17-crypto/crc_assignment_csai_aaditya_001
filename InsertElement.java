import java.util.Scanner;

public class InsertElement {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int[] arr = new int[n + 1];

        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        int p = sc.nextInt();
        int a = sc.nextInt();

        for (int i = n; i > p; i--) {
            arr[i] = arr[i - 1];
        }

        arr[p] = a;

        for (int i = 0; i <= n; i++) {
            System.out.println(arr[i]);
        }
        sc.close();
    }
}
