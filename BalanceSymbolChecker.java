import java.util.Scanner;
import java.util.Stack;

public class BalanceSymbolChecker {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String line = sc.nextLine().trim();

        // Check if input ends with a semicolon
        if (!line.endsWith(";")) {
            System.out.println("ERROR: no END OF STRING in the expression");
            return;
        }

        Stack<Character> stack = new Stack<>();
        boolean isBalanced = true;

        for (int i = 0; i < line.length(); i++) {
            char ch = line.charAt(i);

            if (ch == ';') {
                break;
            }

            if (ch == '(' || ch == '[' || ch == '{') {
                stack.push(ch);
            } else if (ch == ')' || ch == ']' || ch == '}') {
                if (stack.isEmpty()) {
                    isBalanced = false;
                    break;
                }
                char top = stack.pop();
                if ((ch == ')' && top != '(') ||
                    (ch == ']' && top != '[') ||
                    (ch == '}' && top != '{')) {
                    isBalanced = false;
                    break;
                }
            }
        }

        if (isBalanced && stack.isEmpty()) {
            System.out.println("Balance");
        } else {
            System.out.println("Unbalance");
        }
    }
}
