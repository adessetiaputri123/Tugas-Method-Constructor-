package perpustakaan;

public class Buku {

    String kodeBuku;
    String judul;
    double harga;

    // Konstruktor 1
    public Buku() {
        this.kodeBuku = "BK001";
        this.judul = "Pemrograman Java";
        this.harga = 75000;
    }

    // Konstruktor 2
    public Buku(String kodeBuku, String judul, double harga) {
        this.kodeBuku = kodeBuku;
        this.judul = judul;
        this.harga = harga;
    }

    // Method tanpa nilai balik
    public void tampilData() {
        System.out.println("Kode Buku : " + this.kodeBuku);
        System.out.println("Judul     : " + this.judul);
        System.out.println("Harga     : " + this.harga);
        System.out.println("Kategori  : " + this.kategoriHarga());
        System.out.println("-------------------------");
    }

    // Method dengan nilai balik
    public String kategoriHarga() {
        if (this.harga >= 100000) {
            return "Mahal";
        } else {
            return "Terjangkau";
        }
    }
}