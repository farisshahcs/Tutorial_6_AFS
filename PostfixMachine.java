import java.util.Scanner;
import java.util.Stack;

public class PostfixMachine {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String line = sc.nextLine().trim();

        // Check if input ends with a semicolon
        if (!line.endsWith(";")) {
            System.out.println("ERROR: no END OF STRING in the expression");
            return;
        }

        // Remove the trailing semicolon and tokenize by whitespace
        String expr = line.substring(0, line.length() - 1).trim();
        String[] tokens = expr.split("\\s+");

        Stack<Integer> stack = new Stack<>();

        for (String token : tokens) {
            if (token.equals("+") || token.equals("-") || token.equals("*") || token.equals("/")) {
                int operand2 = stack.pop();
                int operand1 = stack.pop();
                int result = 0;

                switch (token) {
                    case "+":
                        result = operand1 + operand2;
                        break;
                    case "-":
                        result = operand1 - operand2;
                        break;
                    case "*":
                        result = operand1 * operand2;
                        break;
                    case "/":
                        result = operand1 / operand2;
                        break;
                }
                stack.push(result);
            } else {
                stack.push(Integer.parseInt(token));
            }
        }

        System.out.println(stack.pop());
    }
}
