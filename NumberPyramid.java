import java.util.Scanner;

public class NumberPyramid {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        for (int i = 1; i <= n; i++) {
            String s = "";
            for (int j = 1; j <= i; j++) {
                s = s + j;
            }
            System.out.println(s);
        }
        sc.close();
    }
}
