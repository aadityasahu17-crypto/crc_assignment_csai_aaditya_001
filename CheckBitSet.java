import java.util.Scanner;

public class CheckBitSet {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int p = sc.nextInt();

        if ((n & (1 << p)) != 0) {
            System.out.println("Set");
        } else {
            System.out.println("Not Set");
        }
        sc.close();
    }
}
