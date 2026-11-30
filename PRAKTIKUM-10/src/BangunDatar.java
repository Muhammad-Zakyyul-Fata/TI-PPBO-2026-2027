public abstract class BangunDatar {
    protected String namaBangun;

    public BangunDatar(String namaBangun){
        this.namaBangun = namaBangun;
    }

    // abstract method; tanpa isi, wajib diisi subclass
    public abstract double hitungLuas();
    public abstract double hitungKeliling();

    // method biasa: berisi kode, diwarisi apa adanya
    public void tampilkanInfo() {
        System.out.println("Nama Bangun   : " + namaBangun);
        System.out.printf("Luas          : %.2f%n", hitungLuas());
        System.out.printf("Keliling      : %.2f%n", hitungKeliling());
    }
}
