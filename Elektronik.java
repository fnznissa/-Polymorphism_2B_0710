package base;

public class Elektronik extends Produk{

    public Elektronik(String nama, double harga, int stok) {
        super(nama, harga, stok);
    }

    @Override
    public double hitungTotalBayar(int jumlah) {
        
    }

    @Override
    public void tampilInfo() {
        super.tampilInfo();
        System.out.println("Kategori: Elektronik");
    }
    
}