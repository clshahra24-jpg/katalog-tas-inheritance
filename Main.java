public class Main {
    public static void main(String[] args) {
        System.out.println("=== KATALOG TAS TERBARU ===");
        
        TasRansel tas1 = new TasRansel("Eiger", "Hitam", 550000, 4);
        TasRansel tas2 = new TasRansel("Exsport", "Biru", 350000, 2);

        tas1.tampilkanInfo();
        tas2.tampilkanInfo();
    }
}
