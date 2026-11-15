public class Tugas {
    public static void main(String[] args) {

        // Array polimorfik berisi 5 object BangunDatar
        BangunDatar[] daftarBangun = {
                new Lingkaran("Lingkaran 1", 7),
                new Persegi("Persegi 1", 5),
                new PersegiPanjang("Persegi Panjang 1", 10, 5),
                new Lingkaran("Lingkaran 2", 10),
                new Persegi("Persegi 2", 8)
        };

        double totalLuas = 0;
        double luasTerbesar = 0;
        String namaTerbesar = "";

        System.out.println("========================================");
        System.out.println("       PROGRAM BANGUN DATAR");
        System.out.println("          POLYMORPHISM");
        System.out.println("========================================");

        // Perulangan polimorfik
        for (BangunDatar bangun : daftarBangun) {

            bangun.tampilkanInfo();

            double luas = bangun.hitungLuas();

            // Menghitung total luas
            totalLuas += luas;

            // Mencari bangun dengan luas terbesar
            if (luas > luasTerbesar) {
                luasTerbesar = luas;
                namaTerbesar = bangun.namaBangun;
            }
        }

        // Menampilkan hasil akhir
        System.out.println("\n========================================");
        System.out.println("             HASIL AKHIR");
        System.out.println("========================================");

        System.out.printf("Total Luas Seluruh Bangun : %.2f%n", totalLuas);

        System.out.println("\nBangun dengan Luas Terbesar:");
        System.out.println("Nama Bangun : " + namaTerbesar);
        System.out.printf("Luas        : %.2f%n", luasTerbesar);

        System.out.println("========================================");
    }
}
