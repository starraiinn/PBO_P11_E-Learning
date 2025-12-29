import java.io.*;
import java.util.ArrayList;

public class SistemPerpustakaan {
    public static void main(String[] args) {
        ArrayList<Buku> daftarBuku = new ArrayList<>();
        String namaFile = "buku.txt";

        daftarBuku.add(new Buku("Laskar Pelangi", "Andrea Hirata", 2005, StatusBuku.TERSEDIA));
        daftarBuku.add(new Buku("Bumi", "Tere Liye", 2014, StatusBuku.DIPINJAM));

        // Simpan ke file
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(namaFile))) {
            for (Buku b : daftarBuku) {
                writer.write(b.toCSV());
                writer.newLine();
            }
        } catch (IOException e) {
            System.out.println("Gagal menyimpan file!");
        }

        // Baca & cari buku
        try (BufferedReader reader = new BufferedReader(new FileReader(namaFile))) {
            String baris;
            while ((baris = reader.readLine()) != null) {
                Buku buku = Buku.fromCSV(baris);
                if (buku.getJudul().equalsIgnoreCase("Bumi")) {
                    System.out.println("Buku ditemukan:");
                    System.out.println(buku);
                }
            }
        } catch (IOException e) {
            System.out.println("Gagal membaca file!");
        }
    }
}
