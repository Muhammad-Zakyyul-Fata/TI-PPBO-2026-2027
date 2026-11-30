public abstract class MetodePembayaran {
    protected String namaMetode;

    public MetodePembayaran(String namaMetode) {
        this.namaMetode = namaMetode;
    }

    public abstract double hitungBiayaAdmin(double jumlah);

    public void prosesPembayaran(double jumlah) {
        double biayaAdmin = hitungBiayaAdmin(jumlah);
        double total = jumlah + biayaAdmin;

        System.out.println("Metode Pembayaran : " + namaMetode);
        System.out.println("Jumlah Belanja    : " + formatRupiah(jumlah));
        System.out.println("Biaya Admin       : " + formatRupiah(biayaAdmin));
        System.out.println("Total Bayar       : " + formatRupiah(total));
    }

    public static String formatRupiah(double jumlah) {
        return "Rp " + String.format("%,.0f", jumlah).replace(',', '.');
    }
}