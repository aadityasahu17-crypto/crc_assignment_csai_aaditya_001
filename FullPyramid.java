import java.util.Scanner;

public class FullPyramid {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        for (int i = 1; i <= n; i++) {
            String s = "";
            for (int j = 1; j <= n - i; j++) {
                s = s + " ";
            }
            for (int j = 1; j <= 2 * i - 1; j++) {
                s = s + "*";
            }
            System.out.println(s);
        }
        sc.close();
    }
}
