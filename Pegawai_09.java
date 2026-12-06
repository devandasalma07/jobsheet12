import java.util.Scanner;

public class Pegawai_09 {
    public static double cariJamTerbanyak(double[] jamPegawai) {
        double max = jamPegawai[0];
        for (int i = 1; i < jamPegawai.length; i++) {
            if (jamPegawai[i] > max) {
                max = jamPegawai[i];
            }
        }
        return max;
    }
    public static String tentukanStatusLembur(double totalJam) {
        if (totalJam > 40) {
            return "LEMBUR";
        } else {
            return "TIDAK LEMBUR";
        }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Masukkan jumlah pegawai: ");
        int jumlahPegawai = sc.nextInt();
        sc.nextLine();

        String[] namaPegawai = new String[jumlahPegawai];
        double[][] jamKerja = new double[jumlahPegawai][5];
        
        for (int i = 0; i < jumlahPegawai; i++) {
            System.out.print("\nNama pegawai ke-" + (i + 1) + ": ");
            namaPegawai[i] = sc.nextLine();

            for (int j = 0; j < 5; j++) {
                double jam;
                do {
                    System.out.print("Jam kerja hari ke-" + (j + 1) + " (0-12): ");
                    jam = sc.nextDouble();
                    if (jam < 0 || jam > 12) {
                        System.out.println("Jam tidak valid. ulangi.");
                    }
                } while (jam < 0 || jam > 12);
                jamKerja[i][j] = jam;
            }
            sc.nextLine();
        }
        System.out.println("\n=== Rekap jam kerja per pegawai ===");
        double[] totalPerHari = new double[5];

        for (int i = 0; i < jumlahPegawai; i++) {
            double totalJam = 0;
            for (int j = 0; j < 5; j++) {
                totalJam += jamKerja[i][j];
                totalPerHari[j] += jamKerja[i][j];
            }
            double terbanyak = cariJamTerbanyak(jamKerja[i]);
            String statusLembur = tentukanStatusLembur(totalJam);
            System.out.printf("%s -> Total: %.1f jam | Terbanyak sehari: %.1f jam | status: %s%n",
                namaPegawai[i], totalJam, terbanyak, statusLembur);
        }
        System.out.println("\n=== Rekap total jam kerja per hari ===");
        int hariTertinggi = 0;
        for (int j = 0; j < 5; j++) {
            System.out.printf("Hari ke-%d: %.1f jam%n", (j + 1), totalPerHari[j]);
            if (totalPerHari[j] > totalPerHari[hariTertinggi]) {
                hariTertinggi = j;
            }
        }
        System.out.printf("Hari dengan total jam kerja tertinggi: Hari ke-%d (%.1f jam)%n", 
            (hariTertinggi + 1), totalPerHari[hariTertinggi]);

            sc.close();
    }
}
