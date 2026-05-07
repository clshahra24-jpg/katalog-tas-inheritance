public class TasRansel extends Tas {
    int jumlahKantong;

    public TasRansel(String merk, String warna, double harga, int jumlahKantong) {
        super(merk, warna, harga); // Mengambil dari constructor induk
        this.jumlahKantong = jumlahKantong;
    }

    @Override
    public void tampilkanInfo() {
        super.tampilkanInfo();
        System.out.println("Jenis: Tas Ransel");
        System.out.println("Jumlah Kantong: " + jumlahKantong);
        System.out.println("---------------------------");
    }
}