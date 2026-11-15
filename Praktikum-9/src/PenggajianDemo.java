public class PenggajianDemo {
    public static void main(String[] args) {

        Pegawai[] daftarPegawai = {
                new Manager("Budi", "M001", 3000000, 1000000),
                new Staff("Siti", "S001", 2000000, 500000),
                new Staff("Andi", "S002", 2000000, 300000),
                new Direktur("Rizky", "D001", 5000000, 2000000, 1000000)
        };

        double totalGaji = 0;

        System.out.println("=== DAFTAR GAJI PEGAWAI ===");

        for (Pegawai pg : daftarPegawai) {
            double gaji = pg.hitungGaji();

            System.out.println("Nama: " + pg.nama);
            System.out.printf("Gaji: Rp%,.0f%n", gaji);

            totalGaji += gaji;

            System.out.printf("Total gaji perusahaan: Rp%,.0f%n", totalGaji);
        }
    }
}
