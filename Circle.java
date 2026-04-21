import java.util.Scanner;

public class Circle {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        double r = sc.nextDouble();
        double a = 3.14 * r * r;
        double c = 2 * 3.14 * r;

        System.out.println(a);
        System.out.println(c);
        sc.close();
    }
}
