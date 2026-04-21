import java.util.Scanner;
import java.util.Stack;

public class BalancedParentheses {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String s = sc.nextLine();
        Stack<Character> st = new Stack<Character>();
        int f = 1;

        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);

            if (c == '(' || c == '{' || c == '[') {
                st.push(c);
            } else if (c == ')' || c == '}' || c == ']') {
                if (st.isEmpty()) {
                    f = 0;
                    break;
                }
                char a = st.pop();
                if ((c == ')' && a != '(') || (c == '}' && a != '{') || (c == ']' && a != '[')) {
                    f = 0;
                    break;
                }
            }
        }

        if (!st.isEmpty()) {
            f = 0;
        }

        if (f == 1) {
            System.out.println("Balanced");
        } else {
            System.out.println("Not Balanced");
        }
        sc.close();
    }
}
