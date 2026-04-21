import java.util.Scanner;

public class FloydsTriangle {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int a = 1;

        for (int i = 1; i <= n; i++) {
            String s = "";
            for (int j = 1; j <= i; j++) {
                s = s + a + " ";
                a++;
            }
            System.out.println(s);
        }
        sc.close();
    }
}
