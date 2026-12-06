import java.util.Scanner;;

public class Internet09 {

    public static double hitungRataRata(double[] hasilUji, int jumlahGagal) {
        int jumlahBerhasil = hasilUji.length - jumlahGagal;
        if (jumlahBerhasil == 0) {
            return 0;
        }
        double total = 0;
        for (double nilai : hasilUji) {
            if (nilai > 0) {
                total += nilai;
            }
        }
        return total;   
    }

    public static String tentukanStatus(double rataRata) {
        if (rataRata >= 20) {
            return "LAYAK";
        } else {
            return "TIDAK LAYAK";
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double[] hasilUji = new double[5];
        int jumlahGagal = 0;
    
    for (int i = 0; i < 5; i++) {
        System.out.print("Uji ke-" + (i + 1) + " (Mbps): ");
        hasilUji[i] = sc.nextDouble();
        if (hasilUji[i] == 0) {
            jumlahGagal++;
        }
    }
    double rataRata = hitungRataRata(hasilUji, jumlahGagal);
    String status = tentukanStatus(rataRata);

    System.out.println("\n--- Hasil Evaluasi ---");
    System.out.println("Jumlah uji gagal : " + jumlahGagal);
    System.out.printf("Rata-rata uji berhasil : %.2f Mbps%n", rataRata);
    System.out.println("Status koneksi : " + status);

    sc.close();
  }
}
