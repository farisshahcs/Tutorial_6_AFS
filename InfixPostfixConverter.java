import java.util.Scanner;
import java.util.Stack;

public class InfixPostfixConverter {

    private static int precedence(char op) {
        switch (op) {
            case '+':
            case '-':
                return 1;
            case '*':
            case '/':
                return 2;
            case '^':
                return 3;
            default:
                return -1;
        }
    }

    public static String infixToPostfix(String infix) {
        Stack<Character> stack = new Stack<>();
        StringBuilder postfix = new StringBuilder();
        int i = 0;

        while (i < infix.length()) {
            char c = infix.charAt(i);

            if (Character.isWhitespace(c)) {
                i++;
                continue;
            }

            // Handle multi-digit numbers or single-letter operands
            if (Character.isDigit(c)) {
                while (i < infix.length() && Character.isDigit(infix.charAt(i))) {
                    postfix.append(infix.charAt(i));
                    i++;
                }
                postfix.append(' ');
                continue;
            } else if (Character.isLetter(c)) {
                postfix.append(c).append(' ');
            } else if (c == '(') {
                stack.push(c);
            } else if (c == ')') {
                while (!stack.isEmpty() && stack.peek() != '(') {
                    postfix.append(stack.pop()).append(' ');
                }
                if (!stack.isEmpty() && stack.peek() == '(') {
                    stack.pop();
                }
            } else { // Operator
                while (!stack.isEmpty() && stack.peek() != '(' &&
                      (precedence(stack.peek()) > precedence(c) ||
                      (precedence(stack.peek()) == precedence(c) && c != '^'))) {
                    postfix.append(stack.pop()).append(' ');
                }
                stack.push(c);
            }
            i++;
        }

        while (!stack.isEmpty()) {
            postfix.append(stack.pop()).append(' ');
        }

        return postfix.toString().trim();
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String infix = sc.nextLine();
        System.out.println(infixToPostfix(infix));
    }
}
