public class Pinguin extends Hewan implements BisaBerenang {

    public Pinguin(String nama) {
        super(nama);

    }

    @Override
    public void bersuara() {
        System.out.println(nama + ": Kwek kwek!");
    }

    @Override
    public void berenang() {
        System.out.println(nama + " Berenang di air");
    }
}
