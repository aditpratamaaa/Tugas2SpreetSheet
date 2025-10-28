

import java.util.Scanner;

public class MainApp {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        Hotel hotel = new Hotel();

        System.out.println("=== SISTEM PEMESANAN KAMAR HOTEL ===");
        System.out.print("Masukkan nama tamu: ");
        String nama = input.nextLine();

        System.out.println("Pilih tipe kamar:");
        System.out.println("1. Standar - Rp300000/malam");
        System.out.println("2. Deluxe  - Rp500000/malam");
        System.out.println("3. Suite   - Rp800000/malam");
        System.out.print("Pilihan Anda: ");
        int pilihan = input.nextInt();

        Kamar kamar = hotel.pilihKamar(pilihan);

        if (kamar == null) {
            System.out.println("Pilihan tidak valid!");
            return;
        }

        System.out.print("Berapa malam menginap: ");
        int jumlahMalam = input.nextInt();

        Pemesanan pemesanan = new Pemesanan(nama, kamar, jumlahMalam);
        pemesanan.tampilkanStruk();

        input.close();
    }
}
