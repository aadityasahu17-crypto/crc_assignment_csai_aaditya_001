import java.util.Scanner;

public class DaysConvert {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        int y = n / 365;
        n = n % 365;
        int w = n / 7;
        int d = n % 7;

        System.out.println(y);
        System.out.println(w);
        System.out.println(d);
        sc.close();
    }
}
