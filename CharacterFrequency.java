import java.util.Scanner;

public class CharacterFrequency {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String s = sc.nextLine();

        for (int i = 0; i < s.length(); i++) {
            char a = s.charAt(i);
            int c = 1;
            int f = 0;

            for (int j = 0; j < i; j++) {
                if (a == s.charAt(j)) {
                    f = 1;
                    break;
                }
            }

            if (f == 0) {
                for (int j = i + 1; j < s.length(); j++) {
                    if (a == s.charAt(j)) {
                        c++;
                    }
                }
                System.out.println(a + " " + c);
            }
        }
        sc.close();
    }
}
