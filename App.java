public class App {
    public static void main(String[] args) {
        
        String namaBarang = "Buku ";
        int jumlah = 3;
        double hargaSatuan = 15000;

        double total = jumlah * hargaSatuan;

        System.out.print("Anda membeli " + jumlah + " " + namaBarang 
                         + "seharga Rp" + (int)hargaSatuan + 
                         ", total belanja Rp" + (int)total);
    }
}
