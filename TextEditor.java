import java.util.Stack;

class TextEditor {
    private String text;
    private Stack<String> undoStack;
    private Stack<String> redoStack;

    public TextEditor() {
        text = "";
        undoStack = new Stack<>();
        redoStack = new Stack<>();
    }

    // Fungsi menulis teks
    public void write(String newText) {
        undoStack.push(text);
        text += newText;
        redoStack.clear();
    }

    // Fungsi undo
    public void undo() {
        if (!undoStack.isEmpty()) {
            redoStack.push(text);
            text = undoStack.pop();
        } else {
            System.out.println("Tidak bisa UNDO!");
        }
    }

    // Fungsi redo
    public void redo() {
        if (!redoStack.isEmpty()) {
            undoStack.push(text);
            text = redoStack.pop();
        } else {
            System.out.println("Tidak bisa REDO!");
        }
    }

    // Fungsi show
    public void show() {
        System.out.println("Isi Text Editor: \"" + text + "\"");
    }

    // Main untuk simulasi
    public static void main(String[] args) {
        TextEditor editor = new TextEditor();

        editor.write("Winda ");
        editor.write("Lapar");
        editor.show();

        editor.undo();
        editor.show();

        editor.redo();
        editor.show();

        editor.write(" Benar");
        editor.show();
    }
}