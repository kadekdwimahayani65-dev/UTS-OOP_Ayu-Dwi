import java.util.Scanner;

class Kasir {
    private String menu;
    private double harga;

    // constructor
    public Kasir(String menu, double harga) {
        this.menu = menu;
        this.harga = harga;
    }

    // getter
    public String getMenu() {
        return menu;
    }

    public double getHarga() {
        return harga;
    }

    // tampil menu
    public void tampilMenu() {
        System.out.println("Menu  : " + menu);
        System.out.println("Harga : Rp " + harga);
    }
}
class Pembeli {

    private String nama;
    private String pesanan;
    private double total;
    private double bayar;
    private double kembalian;

    // constructor
    public Pembeli(String nama, String pesanan,
                    double total, double bayar) {

        this.nama = nama;
        this.pesanan = pesanan;
        this.total = total;
        this.bayar = bayar;
        this.kembalian = bayar - total;
    }

    // pemesanan
    public void pemesanan() {
        System.out.println("\n=== DATA PEMBELI ===");
        System.out.println("Nama      : " + nama);
        System.out.println("Pesanan   : " + pesanan);
    }

    // bukti pembayaran
    public void tampilBukti() {
        System.out.println("\nPembayaran berhasil.");
    }

    // cetak struk
    public void cetakStruk() {
        System.out.println("\n===== STRUK =====");
        System.out.println("Nama Pembeli : " + nama);
        System.out.println("Pesanan      : " + pesanan);
        System.out.println("Total        : Rp " + total);
        System.out.println("Bayar        : Rp " + bayar);
        System.out.println("Kembalian    : Rp " + kembalian);
    }
}

public class POSResto {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        // objek kasir
        Kasir kasir = new Kasir("Nasi Goreng", 15000);

        System.out.println("===== POS RESTO =====");

        // tampil menu
        kasir.tampilMenu();

        // input pembeli
        System.out.print("\nNama Pembeli : ");
        String nama = input.nextLine();

        System.out.print("Pesanan      : ");
        String pesanan = input.nextLine();

        double total = kasir.getHarga();

        System.out.print("Uang Bayar   : ");
        double bayar = input.nextDouble();

        // objek pembeli
        Pembeli pembeli =
                new Pembeli(nama, pesanan, total, bayar);

        // output
        pembeli.pemesanan();
        pembeli.tampilBukti();
        pembeli.cetakStruk();

        input.close();
    }
}
