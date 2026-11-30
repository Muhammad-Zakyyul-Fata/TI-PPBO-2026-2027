import java.util.Scanner;
public class PembayaranDemo {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.println("==================================");
        System.out.println("       SISTEM PEMBAYARAN TOKO");
        System.out.println("==================================");

        System.out.print("Masukkan nominal belanja: Rp ");
        double jumlah = input.nextDouble();

        if (jumlah <= 0 || jumlah >= 10000000) {
            System.out.println("Nominal harus lebih dari 0 dan kurang dari 10 juta.");
            input.close();
            return;
        }

        MetodePembayaran[] daftar = {
                new Tunai(),
                new KartuKredit(),
                new EWallet(),
                new KartuKredit()
        };

        double totalTerendah = Double.MAX_VALUE;
        String metodeTerbaik = "";

        System.out.println("\n========== HASIL PEMBAYARAN ==========");

        for (MetodePembayaran metode : daftar) {

            metode.prosesPembayaran(jumlah);

            double cashback = 0;

            if (metode instanceof BisaCashback) {
                BisaCashback bc = (BisaCashback) metode;
                cashback = bc.hitungCashback(jumlah);

                System.out.println("Cashback          : "
                        + MetodePembayaran.formatRupiah(cashback));
            }

            double totalBersih =
                    jumlah + metode.hitungBiayaAdmin(jumlah) - cashback;

            System.out.println("Total Bersih      : "
                    + MetodePembayaran.formatRupiah(totalBersih));

            System.out.println("--------------------------------------");

            if (totalBersih < totalTerendah) {
                totalTerendah = totalBersih;
                metodeTerbaik = metode.namaMetode;
            }
        }

        System.out.println("\n======================================");
        System.out.println("METODE PEMBAYARAN PALING HEMAT");
        System.out.println("Metode       : " + metodeTerbaik);
        System.out.println("Total Bersih : "
                + MetodePembayaran.formatRupiah(totalTerendah));
        System.out.println("======================================");

        input.close();
    }
}