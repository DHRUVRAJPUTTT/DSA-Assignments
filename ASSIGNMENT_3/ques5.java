import java.util.Scanner;
import java.util.Stack;

public class ques5 {

    public static int evaluatePostfix(String exp) {
        Stack<Integer> st = new Stack<>();

        for (char ch : exp.toCharArray()) {
            if (Character.isWhitespace(ch)) {
                continue;
            }

            if (Character.isDigit(ch)) {
                st.push(ch - '0');
            } else {
                int val2 = st.pop();
                int val1 = st.pop();

                switch (ch) {
                    case '+':
                        st.push(val1 + val2);
                        break;
                    case '-':
                        st.push(val1 - val2);
                        break;
                    case '*':
                        st.push(val1 * val2);
                        break;
                    case '/':
                        st.push(val1 / val2);
                        break;
                }
            }
        }
        return st.pop();
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter a postfix expression (single-digit operands, no spaces needed): ");
        String exp = scanner.nextLine();

        System.out.println("Result: " + evaluatePostfix(exp));
        scanner.close();
    }
}