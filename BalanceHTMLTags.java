import java.util.Scanner;
import java.util.Stack;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class BalanceHTMLTags {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        StringBuilder htmlInput = new StringBuilder();

        // Read all lines of HTML input
        while (sc.hasNextLine()) {
            String line = sc.nextLine();
            if (line.isEmpty()) {
                break;
            }
            htmlInput.append(line).append(" ");
        }

        Stack<String> stack = new Stack<>();
        Pattern tagPattern = Pattern.compile("</?[a-zA-Z0-9]+>");
        Matcher matcher = tagPattern.matcher(htmlInput.toString());

        boolean isBalanced = true;

        while (matcher.find()) {
            String tag = matcher.group();

            if (!tag.startsWith("</")) {
                // Opening tag: extract tag name (e.g., "<p>" -> "p")
                String tagName = tag.substring(1, tag.length() - 1).toLowerCase();
                stack.push(tagName);
            } else {
                // Closing tag: extract tag name (e.g., "</p>" -> "p")
                String tagName = tag.substring(2, tag.length() - 1).toLowerCase();
                if (stack.isEmpty() || !stack.pop().equals(tagName)) {
                    isBalanced = false;
                    break;
                }
            }
        }

        if (isBalanced && stack.isEmpty()) {
            System.out.println("Balance");
        } else {
            System.out.println("Not balance");
        }
    }
}
