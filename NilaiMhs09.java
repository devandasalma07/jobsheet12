import java.util.Scanner;

public class NilaiMhs09 {

    public static double hitungNilaiAkhir(double kuis, double uts, double uas, double rataTugas) {
        return (0.35*kuis) + (0.15*uts) + (0.30*uas) + (0.20*rataTugas);
    }
    public static String tentukanStatus(double nilaiAkhir) {
        if (nilaiAkhir > 50) {
            return "LULUS";
        } else {
            return "TIDAK LULUS";
        }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int jumlahMahasiswa = 0;
        int jumlahLulus = 0;
        int jumlahTidakLulus = 0;
        String tambah;

        do {
            System.out.print("\nNama mahasiswa: ");
            String nama = sc.nextLine();

            double kuis;
            do {
                System.out.print("Nilai kuis (0-100): ");
                kuis = sc.nextDouble();
                if (kuis < 0 || kuis > 100) {
                    System.out.println("Nilai tidak valid (0-100), ulangi.");
                }
            } while (kuis < 0 || kuis > 100);

            double uts;
            do {
                System.out.print("Nilai UTS (0-100): ");
                uts = sc.nextDouble();
                if (uts < 0 || uts > 100) {
                    System.out.println("Nilai tidak valid (0-100), ulangi.");
                }
            } while (uts < 0 || uts > 100);

            double uas;
            do {
                System.out.print("Nilai UAS (0-100): ");
                uas = sc.nextDouble();
                if (uas < 0 || uas > 100) {
                    System.out.println("Nilai tidak valid (0-100), ulangi.");
                }
            } while (uas < 0 || kuis > 100);

            double totalTugas = 0;
            for (int i = 0; i < 5; i++) {
                double nilaiTugas;
                do {
                    System.out.print("Nilai Tugas ke-" + (i+1) + " (0-100): ");
                    nilaiTugas = sc.nextDouble();
                    if (nilaiTugas < 0 || nilaiTugas > 100) {
                        System.out.println("Nilai tidak valid (0-100), ulangi.");
                    }
                } while (nilaiTugas < 0 || nilaiTugas > 100);
                totalTugas += nilaiTugas;
            }
            double rataTugas = totalTugas / 5.0;

            double n = hitungNilaiAkhir(kuis, uts, uas, rataTugas);
            String status = tentukanStatus(n);

            jumlahMahasiswa++;
            if (status.equals("LULUS")) {
                jumlahLulus++;
            } else {
                jumlahTidakLulus++;
            }
            System.out.printf("Hasil %s -> Nilai Akhir: %.2f | Status: %s%n", nama, n, status);
            sc.nextLine();
            do {
                System.out.print("Tambah mahasiswa? (y/t): ");
                tambah = sc.nextLine().trim().toLowerCase();
            } while (!tambah.equals("y") && !tambah.equals("t"));
        } while (tambah.equals("y"));

        System.out.println("\n=== Rekap akhir kelas ===");
        System.out.println("Jumlah mahasiswa   : " + jumlahMahasiswa);
        System.out.println("jumlah lulus       : " + jumlahLulus);
        System.out.println("Jumlah tidak lulus : " + jumlahTidakLulus);

        sc.close();
    }
}
