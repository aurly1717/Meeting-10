import java.io.FileWriter;
import java.io.FileReader;
import java.io.IOException;

public class FileHandlingAssignment {
    public static void main(String[] args) {
        String filename = "data.txt";

        // 1. Membuat file dan menulis teks ke dalamnya
        try (FileWriter writer = new FileWriter(filename)) {
            writer.write("Hello, this is content inside data.txt!\n");
            writer.write("This file was created using Java.");
            System.out.println("File berhasil dibuat dan ditulis.");
        } catch (IOException e) {
            System.out.println("Terjadi kesalahan saat menulis file: " + e.getMessage());
        }

        // 2. Membaca isi file dan menampilkannya ke console
        try (FileReader reader = new FileReader(filename)) {
            int character;
            System.out.println("\nIsi file data.txt:");
            while ((character = reader.read()) != -1) {
                System.out.print((char) character);
            }
        } 
        // 3. Menangani File Not Found & I/O Error
        catch (IOException e) {
            System.out.println("Terjadi kesalahan saat membaca file: " + e.getMessage());
        }
    }
}
