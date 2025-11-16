import java.util.Stack;
import java.util.Scanner;

public class Text {

    private Stack<String> stackUndo;
    private Stack<String> stackRedo;
    private String teksSekarang;

    public Text() {
        stackUndo = new Stack<String>();
        stackRedo = new Stack<String>();
        teksSekarang = "";
    }

    public void write(String text) {
        stackUndo.push(teksSekarang);
        teksSekarang = teksSekarang + text;

        System.out.println("Teks '" + text + "' ditambahkan.");
    }
    public void show() {
        System.out.println("\n--- Isi Teks Saat Ini ---");
        if (teksSekarang.isEmpty()) {
            System.out.println("[ KOSONG ]");
        } else {
            System.out.println(teksSekarang);
        }
        System.out.println("-------------------------");
    }

    public void undo() {
        if (stackUndo.isEmpty()) {
            System.out.println(">>> Tidak ada lagi yang bisa di-undo.");
            return;
        }
        String stateLama = stackUndo.pop();
        stackRedo.push(teksSekarang);
        teksSekarang = stateLama;
        System.out.println(">>> Undo berhasil.");
    }

    public void redo() {
        if (stackRedo.isEmpty()) {
            System.out.println(">>> Tidak ada lagi yang bisa di-redo.");
            return;
        }

        String stateBaru = stackRedo.pop();
        stackUndo.push(teksSekarang);
        teksSekarang = stateBaru;
        System.out.println(">>> Redo berhasil.");
    }

    public static void main(String[] args) {
        Text editor = new Text();
        Scanner scanner = new Scanner(System.in);

        System.out.println("=== Text Editor ===");
        System.out.println("Perintah yang tersedia:");
        System.out.println("1. write");
        System.out.println("2. show");
        System.out.println("3. undo");
        System.out.println("4. redo");
        System.out.println("5. exit");
        System.out.println("============================");

        boolean jalan = true;
        while (jalan) {
            System.out.print("\nMasukkan perintah: ");
            String input = scanner.nextLine();
            String[] parts = input.split(" ", 2);
            String command = parts[0].toLowerCase();

            switch (command) {
                case "write":
                    if (parts.length < 2) {
                        System.out.println("Error: Perintah 'write' butuh teks. Contoh: write Halo");
                    } else {
                        editor.write(parts[1]);
                    }
                    break;
                case "show":
                    editor.show();
                    break;
                case "undo":
                    editor.undo();
                    editor.show();
                    break;
                case "redo":
                    editor.redo();
                    editor.show();
                    break;
                case "exit":
                    System.out.println("Keluar dari text editor. Terima kasih!");
                    jalan = false;
                    break;
                default:
                    System.out.println("Perintah tidak valid. Coba lagi.");
                    break;
            }
        }
    }
}