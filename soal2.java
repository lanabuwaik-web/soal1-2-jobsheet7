import java.util.Scanner;
public class soal2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Scanner input = new Scanner(System.in);
        int jenis;
        int durasi;
        int total=0;

        
            System.out.print("Masukkan jenis kendaraan (1. Mobil, 2. Motor, 0=keluar): ");
            jenis = input.nextInt();
            System.out.print("Masukkan durasi parkir (dalam jam): ");
            durasi = input.nextInt();

            // Validasi input negatif
            if (durasi < 0 || (jenis != 1 && jenis != 2)) {
                System.out.println("Input tidak valid! Silakan masukkan ulang.");
                return;
            }

            if (jenis == 1) { // Mobil
                if (durasi <= 2) {
                    total = durasi * 5000;
                } else {
                    total = 2 * 5000 + (durasi - 2) * 3000;
                }
            } else if (jenis == 2) { // Motor
                if (durasi <= 2) {
                    total = durasi * 3000;
                } else {
                    total = 2 * 3000 + (durasi - 2) * 2000;
                }
           
            }
            while (jenis != 0)  {
            System.out.println("Total biaya parkir: Rp " + total);
            break;
        }
    }
    
}
