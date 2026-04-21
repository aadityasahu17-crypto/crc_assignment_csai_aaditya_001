import java.util.Scanner;

public class PascalsTriangle {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        for (int i = 0; i < n; i++) {
            int a = 1;
            String s = "";
            for (int j = 0; j <= i; j++) {
                s = s + a + " ";
                a = a * (i - j) / (j + 1);
            }
            System.out.println(s);
        }
        sc.close();
    }
}
