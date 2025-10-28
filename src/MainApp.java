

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

        double totalBayar = pemesanan.hitungTotal();
        System.out.println("\nTotal biaya yang harus dibayar: Rp" + totalBayar);

        double bayar;
        do {
            System.out.print("Masukkan jumlah uang yang dibayarkan: Rp");
            bayar = input.nextDouble();

            if (bayar < totalBayar) {
                System.out.println("Uang tidak cukup. Silakan masukkan jumlah yang mencukupi.");
            }
        } while (bayar < totalBayar);

        double kembalian = bayar - totalBayar;

        System.out.println("Jumlah dibayar : Rp" + bayar);
        System.out.println("Kembalian      : Rp" + kembalian);
        System.out.println("\nTerima kasih telah memesan di Hotel Kami!");

        pemesanan.tampilkanStruk();

        input.close();
    }
}
