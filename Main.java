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

    // Fungsi write
    public void write(String newText) {
        undoStack.push(text);     // simpan kondisi sebelumnya
        text += newText;          // tambahkan teks
        redoStack.clear();        // hapus redo jika ada perubahan baru
    }

    // Fungsi undo
    public void undo() {
        if (!undoStack.isEmpty()) {
            redoStack.push(text);
            text = undoStack.pop();
        } else {
            System.out.println("Tidak ada aksi untuk undo.");
        }
    }

    // Fungsi redo
    public void redo() {
        if (!redoStack.isEmpty()) {
            undoStack.push(text);
            text = redoStack.pop();
        } else {
            System.out.println("Tidak ada aksi untuk redo.");
        }
    }

    // Fungsi show
    public void show() {
        System.out.println("Isi Text Editor:");
        System.out.println(text);
    }
}

public class Main {
    public static void main(String[] args) {
        TextEditor editor = new TextEditor();

        editor.write("Halo");
        editor.write(" Dunia");
        editor.show();

        editor.undo();
        editor.show();

        editor.redo();
        editor.show();
    }
}
