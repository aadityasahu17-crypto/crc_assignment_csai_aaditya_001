import java.util.Scanner;

public class OnlyAlphabets {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String s = sc.nextLine();
        String a = "";

        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            if ((c >= 'a' && c <= 'z') || (c >= 'A' && c <= 'Z')) {
                a = a + c;
            }
        }

        System.out.println(a);
        sc.close();
    }
}
