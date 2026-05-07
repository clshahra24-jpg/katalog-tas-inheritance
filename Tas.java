public class Tas {
    String merk;
    String warna;
    double harga;

    public Tas(String merk, String warna, double harga) {
        this.merk = merk;
        this.warna = warna;
        this.harga = harga;
    }

    public void tampilkanInfo() {
        System.out.println("Merk: " + merk);
        System.out.println("Warna: " + warna);
        System.out.println("Harga: Rp" + harga);
    }
}