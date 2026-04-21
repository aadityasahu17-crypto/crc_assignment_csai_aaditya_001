import java.util.Scanner;

public class CountCharacters {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String s = sc.nextLine();
        int v = 0;
        int c = 0;
        int d = 0;
        int sp = 0;

        for (int i = 0; i < s.length(); i++) {
            char a = s.charAt(i);

            if (a == 'a' || a == 'e' || a == 'i' || a == 'o' || a == 'u' ||
                a == 'A' || a == 'E' || a == 'I' || a == 'O' || a == 'U') {
                v++;
            } else if ((a >= 'a' && a <= 'z') || (a >= 'A' && a <= 'Z')) {
                c++;
            } else if (a >= '0' && a <= '9') {
                d++;
            } else if (a == ' ') {
                sp++;
            }
        }

        System.out.println(v);
        System.out.println(c);
        System.out.println(d);
        System.out.println(sp);
        sc.close();
    }
}
