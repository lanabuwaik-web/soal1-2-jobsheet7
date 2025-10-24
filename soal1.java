import java.util.Scanner;
public class soal1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Scanner input = new Scanner(System.in);
        double hargaKopi = 12000, hargaTeh = 7000, hargaRoti = 20000;
        int jumlahKopi, jumlahTeh, jumlahRoti;
        

        int HARGA_TIKET = 50000;
        int totalTiket = 0;
        double totalPenjualan = 0;
        
        while (true) {
            System.out.print("Masukkan jumlah tiket yang dibeli: ");
            int jumlahTiket = input.nextInt();

            // Validasi input negatif
            if (jumlahTiket < 0) {
                System.out.println("Jumlah tiket tidak valid! Silakan masukkan ulang.");
                continue;
            }

            double totalHarga = jumlahTiket * HARGA_TIKET;
            double diskon = 0;

            // Hitung diskon
            if (jumlahTiket > 10) {
                diskon = 0.15 * totalHarga;
            } else if (jumlahTiket > 4) {
                diskon = 0.10 * totalHarga;
            }

            totalHarga -= diskon;

            System.out.println("Total harga untuk pelanggan ini: Rp " + totalHarga);

            totalTiket += jumlahTiket;
            totalPenjualan += totalHarga;
            break;
        }
        System.out.println("\n=== HASIL PENJUALAN HARI INI ===");
        System.out.println("Total tiket terjual : " + totalTiket);
        System.out.println("Total pendapatan    : Rp " + totalPenjualan);
        
        input.close();
        sc.close();

        
    }   
}