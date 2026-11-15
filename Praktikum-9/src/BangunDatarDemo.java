
public class BangunDatarDemo {
    public static void main(String[] args) {

        BangunDatar[] daftarBangun = {
                new Lingkaran("Lingkaran 1", 7),
                new Persegi("Persegi 1", 5),
                new Lingkaran("Lingkaran 2", 10),
                new Persegi("Persegi 2", 8)
        };

        for (BangunDatar bangun : daftarBangun) {
            bangun.tampilkanInfo();
        }
    }
}
