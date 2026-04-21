import java.util.Scanner;

public class NumberChecks {
    static void prime(int n) {
        int c = 0;
        for (int i = 1; i <= n; i++) {
            if (n % i == 0) {
                c++;
            }
        }
        if (c == 2) {
            System.out.println("Prime");
        } else {
            System.out.println("Not Prime");
        }
    }

    static void armstrong(int n) {
        int a = n;
        int s = 0;
        while (n > 0) {
            int d = n % 10;
            s = s + d * d * d;
            n = n / 10;
        }
        if (a == s) {
            System.out.println("Armstrong");
        } else {
            System.out.println("Not Armstrong");
        }
    }

    static void perfect(int n) {
        int s = 0;
        for (int i = 1; i < n; i++) {
            if (n % i == 0) {
                s = s + i;
            }
        }
        if (s == n) {
            System.out.println("Perfect");
        } else {
            System.out.println("Not Perfect");
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        prime(n);
        armstrong(n);
        perfect(n);
        sc.close();
    }
}
