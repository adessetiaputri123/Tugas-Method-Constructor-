package perpustakaan;

public class AplikasiBuku {

    public static void main(String[] args) {

        System.out.println("DATA BUKU PERPUSTAKAAN");

        Buku buku1 = new Buku();
        Buku buku2 = new Buku("BK002", "Basis Data", 120000);

        buku1.tampilData();
        buku2.tampilData();
    }
}