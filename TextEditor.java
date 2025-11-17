import java.util.Stack;
import java.util.Scanner;

public class TextEditor {
    private String text = "";
    private Stack<String> undoStack = new Stack<>();
    private Stack<String> redoStack = new Stack<>();

    public void write(String newText) {
        undoStack.push(text);
        text += newText;
        redoStack.clear();
    }

    public void undo() {
        if (!undoStack.isEmpty()) {
            redoStack.push(text);
            text = undoStack.pop();
        } else {
            System.out.println("Tidak ada yang bisa di-undo!");
        }
    }

    public void redo() {
        if (!redoStack.isEmpty()) {
            undoStack.push(text);
            text = redoStack.pop();
        } else {
            System.out.println("Tidak ada yang bisa di-redo!");
        }
    }

    public void show() {
        System.out.println("Isi Editor: " + text);
    }
    
    public static void main(String[] args) {
        TextEditor editor = new TextEditor();
        Scanner input = new Scanner(System.in);
        String perintah;

        while (true) {
            System.out.println("\nMenu:");
            System.out.println("1. write");
            System.out.println("2. undo");
            System.out.println("3. redo");
            System.out.println("4. show");
            System.out.println("5. exit");
            System.out.print("Masukkan perintah: ");
            perintah = input.nextLine();

            switch (perintah) {
                case "write":
                    System.out.print("Masukkan teks: ");
                    String teksBaru = input.nextLine();
                    editor.write(teksBaru);
                    break;

                case "undo":
                    editor.undo();
                    break;

                case "redo":
                    editor.redo();
                    break;

                case "show":
                    editor.show();
                    break;

                case "exit":
                    System.out.println("Program selesai.");
                    return;

                default:
                    System.out.println("Perintah tidak valid!");
            }
        }
    }
}

