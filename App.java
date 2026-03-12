
import java.util.ArrayList;
import java.util.Scanner;

class Mahasiswa {

    String nim;
    String nama;
    String jurusan;

    Mahasiswa(String nim, String nama, String jurusan) {
        this.nim = nim;
        this.nama = nama;
        this.jurusan = jurusan;
    }
}

public class App {

    static ArrayList<Mahasiswa> data = new ArrayList<>();
    static Scanner input = new Scanner(System.in);

    public static void main(String[] args) {

        int pilih;

        do {

            System.out.println("\n===== SISTEM DATA MAHASISWA =====");
            System.out.println("1. Tambah Data");
            System.out.println("2. Tampil Data");
            System.out.println("3. Update Data");
            System.out.println("4. Hapus Data");
            System.out.println("5. Keluar");

            System.out.print("Pilih menu: ");
            pilih = input.nextInt();
            input.nextLine();

            if (pilih == 1) {
                tambahData();
            }
            else if (pilih == 2) {
                tampilData();
            }
            else if (pilih == 3) {
                updateData();
            }
            else if (pilih == 4) {
                hapusData();
            }

        } while (pilih != 5);

    }

    static void tambahData() {

        System.out.print("Masukkan NIM: ");
        String nim = input.nextLine();

        System.out.print("Masukkan Nama: ");
        String nama = input.nextLine();

        System.out.print("Masukkan Jurusan: ");
        String jurusan = input.nextLine();

        Mahasiswa m = new Mahasiswa(nim, nama, jurusan);
        data.add(m);

        System.out.println("Data berhasil ditambahkan.");

    }

    static void tampilData() {

        if (data.size() == 0) {
            System.out.println("Belum ada data.");
        }
        else {

            for (int i = 0; i < data.size(); i++) {

                Mahasiswa m = data.get(i);

                System.out.println("\nData ke-" + (i + 1));
                System.out.println("NIM: " + m.nim);
                System.out.println("Nama: " + m.nama);
                System.out.println("Jurusan: " + m.jurusan);

            }

        }

    }

    static void updateData() {

        System.out.print("Masukkan NIM yang ingin diubah: ");
        String nim = input.nextLine();

        for (Mahasiswa m : data) {

            if (m.nim.equals(nim)) {

                System.out.print("Nama baru: ");
                m.nama = input.nextLine();

                System.out.print("Jurusan baru: ");
                m.jurusan = input.nextLine();

                System.out.println("Data berhasil diupdate.");
                return;

            }

        }

        System.out.println("Data tidak ditemukan.");

    }

    static void hapusData() {

        System.out.print("Masukkan NIM yang ingin dihapus: ");
        String nim = input.nextLine();

        for (int i = 0; i < data.size(); i++) {

            if (data.get(i).nim.equals(nim)) {

                data.remove(i);

                System.out.println("Data berhasil dihapus.");
                return;

            }

        }

        System.out.println("Data tidak ditemukan.");

    }

}