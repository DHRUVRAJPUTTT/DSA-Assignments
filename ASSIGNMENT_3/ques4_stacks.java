import java.util.Scanner;
import java.util.Stack;

public class ques4_stacks {
    static int precedence(char op) {
        switch (op) {
            case '+':
            case '-':
                return 1;
            case '*':
            case '/':
                return 2;
            case '^':
                return 3;
        }
        return 0;
    }

    static boolean isOperator(char c) {
        return (c == '+' || c == '-' || c == '*' || c == '/' || c == '^');
    }

    public static String infixToPostfix(String infix) {

        Stack<Character> st = new Stack<>();
        StringBuilder postfix = new StringBuilder();

        // Iterate over the infix expression character by character
        for (char ch : infix.toCharArray()) {
            if (Character.isWhitespace(ch)) {
                continue;
            }

            // If the character is a letter or a digit (operand), append it to the result
            if (Character.isLetterOrDigit(ch)) {
                postfix.append(ch);
            }
            // If the character is an opening parenthesis, push it onto the stack
            else if (ch == '(') {
                st.push(ch);
            }
            // If the character is a closing parenthesis
            else if (ch == ')') {
                // Pop from the stack and append to the result until an opening parenthesis is
                // found
                while (!st.isEmpty() && st.peek() != '(') {
                    postfix.append(st.pop());
                }
                if (!st.isEmpty()) {
                    st.pop(); // Pop the opening parenthesis '('
                }
            }
            // If the character is an operator
            else if (isOperator(ch)) {
                // Pop from the stack while the operator at the top has higher or equal
                // precedence
                while (!st.isEmpty() && precedence(st.peek()) >= precedence(ch)) {
                    postfix.append(st.pop());
                }
                st.push(ch); // Push the current operator onto the stack
            }
        }

        // Pop any remaining operators from the stack and append them to the result
        while (!st.isEmpty()) {
            postfix.append(st.pop());
        }

        return postfix.toString();
    }

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter an infix expression: ");
        String infix = scanner.nextLine();

        String postfix = infixToPostfix(infix);
        System.out.println("Postfix expression: " + postfix);

        scanner.close();
    }
}