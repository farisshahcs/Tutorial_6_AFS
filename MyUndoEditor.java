import java.util.Scanner;

public class MyUndoEditor {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        UndoEditor editor = new UndoEditor();

        while (sc.hasNextLine()) {
            String input = sc.nextLine().trim();

            if (input.equals("EXIT")) {
                break;
            } else if (input.equalsIgnoreCase("UNDO")) {
                editor.undo();
            } else if (!input.isEmpty()) {
                editor.addText(input);
            }
        }

        editor.displayFinalSentence();
        editor.displayUndoHistory();
    }
}
