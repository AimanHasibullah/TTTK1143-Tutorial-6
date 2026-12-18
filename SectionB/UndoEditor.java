import java.util.*;
public class UndoEditor {
    private Stack<String> textStack, undoStack;
    public UndoEditor() { textStack = new Stack<>(); undoStack = new Stack<>(); }
    public void addText(String word) { textStack.push(word); }
    public String undo() {
        if (textStack.empty()) { System.out.println("Nothing to undo."); return null; }
        String word = textStack.pop(); undoStack.push(word); return word;
    }
    public void displayUndoHistory() {
        System.out.println("Undo history:");
        System.out.println(String.join(" ", undoStack));
    }
    public void displayFinalSentence() {
        System.out.println("Final sentence:");
        System.out.println(String.join(" ", textStack));
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        UndoEditor editor = new UndoEditor();
        while (sc.hasNextLine()) {
            String word = sc.nextLine();
            if (word.equals("EXIT")) break;
            if (word.equalsIgnoreCase("UNDO")) editor.undo(); else editor.addText(word);
        }
        editor.displayFinalSentence(); editor.displayUndoHistory();
    }
}
