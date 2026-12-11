package javaapplication2;

import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;

public class Main {

    public static void main(String[] args) {

        DecimalFormat rupiah = new DecimalFormat("#,##0");
        DecimalFormatSymbols simbol =
            new DecimalFormatSymbols();

        simbol.setGroupingSeparator('.');
        rupiah.setDecimalFormatSymbols(simbol);

        // Membuat data barang
        Barang barang = new Barang(
            "BRG001",
            "Aqua 600ml",
            3000,
            50
        );

        // Bagian 1: Input data barang
        System.out.println("=== INPUT DATA BARANG ===");
        System.out.println("ID Barang   : " +
            barang.getIdBarang());
        System.out.println("Nama Barang : " +
            barang.getNamaBarang());
        System.out.println("Harga       : " +
            rupiah.format(barang.getHarga()));
        System.out.println("Stok        : " +
            barang.getStok());
        System.out.println("Data barang berhasil disimpan!");

        // Bagian 2: Transaksi penjualan member
        System.out.println();
        System.out.println(
            "=== TRANSAKSI PENJUALAN ==="
        );

        String kodeMember = "MBR001";
        String kodeTransaksi = "TRS001";
        String paket = "Hemat Sehat (Aqua + Roti)";

        int jumlahAqua = 2;
        double hargaAqua = 3000;
        double hargaRoti = 2000;
        double diskon = 800;

        double totalAqua = jumlahAqua * hargaAqua;
        double total = totalAqua + hargaRoti;
        double totalBayar = total - diskon;

        System.out.println(
            "Kode Member (kosong jika non-member): "
            + kodeMember
        );
        System.out.println("Pilih Paket Bundling (Y/T): Y");
        System.out.println("Pilih Paket: 1. " + paket
            + " - Rp " + rupiah.format(total));
        System.out.println("Total Belanja : Rp "
            + rupiah.format(total));
        System.out.println("Diskon Member : Rp "
            + rupiah.format(diskon));
        System.out.println("Total Bayar   : Rp "
            + rupiah.format(totalBayar));
        System.out.println("Metode Bayar  : Tunai");

        // Mengurangi stok sesuai jumlah barang yang dibeli
        barang.kurangiStok(jumlahAqua);

        // Bagian 3: Struk transaksi
        System.out.println();
        System.out.println("=== STRUK TRANSAKSI ===");
        System.out.println("No. Transaksi : " + kodeTransaksi);
        System.out.println("Tanggal       : 24-05-2025 10:30:15");
        System.out.println("Item          : Aqua 600ml x 2");
        System.out.println("Total         : Rp "
            + rupiah.format(total));
        System.out.println("Diskon        : Rp "
            + rupiah.format(diskon));
        System.out.println("Bayar         : Rp "
            + rupiah.format(totalBayar));
        System.out.println("Terima Kasih!");
    }
}
