import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Date;

public class Latihan4FileWriting {
    public static void main(String[] args) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter("log.txt", true))) {
            writer.write(new Date() + " - Program dijalankan");
            writer.newLine();

            System.out.println("Log berhasil ditulis!");
        } catch (IOException e) {
            System.out.println("Gagal menulis log!");
        }
    }
}
