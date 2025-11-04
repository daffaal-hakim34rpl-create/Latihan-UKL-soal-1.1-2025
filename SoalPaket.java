package PakFirdausa;
import java.util.Scanner;

public class SoalPaket {
    public static double OperasiBiayaPerKg(double jarak) {
        if (jarak <= 10) {
            return 4250.0;
        } else {
            return 6000.0;
        }
    }

    public static double OperasiVolume(double panjang, double lebar, double tinggi) {
        return panjang * lebar *tinggi;
    }

    public static double OperasiBiayaTambahan(double volume) {
        if (volume > 100) {
            return 50000.0;
        } else {
            return 0.0;
        }
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("=== Program Biaya Pengiriman Paket ===");

        //input berat
        System.out.println("Masukan berat paket (Kg) :");
        double berat =  input.nextDouble();

        //input jarak
        System.out.println("Masukkan Jarak tempuh (Km)");
        double jarak = input.nextDouble();

        //input ukuran volume
        System.out.println("Ukuran paket (Cm) :");
        System.out.println("Masukkan Ukuran Panjang (Cm) :");
        double panjang = input.nextDouble();
        System.out.println("Masukan Ukuran Lebar (Cm) :");
        double lebar = input.nextDouble();
        System.out.println("Masukkan Ukuran Tinggi (Cm) :");
        double tinggi  = input.nextDouble();

        //operasi

        double BiayaPerKg = OperasiBiayaPerKg(jarak);
        double TotalBiayaperKg = berat * BiayaPerKg;

        double volume = OperasiVolume(panjang, lebar, tinggi);
        double TotalBiayaVolume = OperasiBiayaTambahan(volume);

        double TotalBiaya = TotalBiayaperKg + TotalBiayaVolume;
        

        //Output
        System.out.println("Rincian Biaya Berikut :");
        System.out.println("-----------------------");

        System.out.printf("Berat Paket: %,.0f\n", berat);
        System.out.printf("Jarak Tempuh: %.1f km\n", jarak);

        System.out.println("------------------------");
        System.out.printf("Biaya per Kg: Rp %,.0f\n", BiayaPerKg);
        System.out.printf("Total Biaya Berat: Rp %,.0f\n", TotalBiayaperKg);

        System.out.printf("Volume Paket: %.2f cm³\n", volume);
        System.out.printf("Biaya Volume Tambaha: Rp %,.0f\n",TotalBiayaVolume);

        System.out.println("-------------------------");
        System.out.printf("**TOTAL BIAYA PENGIRIMAN: Rp %,.0f**\n",TotalBiaya);
        System.out.println("=========================");

        input.close();
    }
}