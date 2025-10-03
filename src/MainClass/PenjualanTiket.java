/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package MainClass;
import models.Tiket;
import models.TiketBioskop;
import models.Pembeli;
import java.util.ArrayList;
import java.util.Scanner;
import java.text.DecimalFormat;

/**
 *
 * @author User
 */
public class PenjualanTiket {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        DecimalFormat formatJam = new DecimalFormat("0.00");
        
        System.out.println("ARSYA APRICIA PURNOMO");
        System.out.println("2410631170012");
        System.out.println("3C");
        System.out.println("\n-----------------------------------------------------");
        System.out.println("Halo, pejuang spoiler!");
        System.out.println("Selamat datang di dunia layar lebar digital!");
        System.out.println("Sebelum kena bocoran, buruan booking tiketmu di sini!");
        System.out.println("-------------------------------------------------------\n");
        System.out.println("Silahkan Memilih Tiket Pesanan Anda ");
        
        ArrayList<Tiket> daftarTiket = new ArrayList<>();
        daftarTiket.add(new TiketBioskop("Avengers: Doomsday ",0.0, 35000));
        daftarTiket.add(new TiketBioskop("Avengers Infinity War ",0.0, 35000));
        daftarTiket.add(new TiketBioskop("Black Panther Wakanda Forever ",0.0, 35000));
        daftarTiket.add(new TiketBioskop("Caption Marvel ",0.0, 35000));
        daftarTiket.add(new TiketBioskop("Thor Love and Thunder ",0.0, 35000));
        daftarTiket.add(new TiketBioskop("Doctor Strange In The Multiverse of Madness ",0.0, 35000));
        daftarTiket.add(new TiketBioskop("Guardiands Of The Galaxy Vol.2 ",0.0, 35000));
        daftarTiket.add(new TiketBioskop("Spider-Man: No Way Home ",0.0, 35000));
        daftarTiket.add(new TiketBioskop("Ant-Man and the Wasp ",0.0, 35000));
        daftarTiket.add(new TiketBioskop("Thunderbolts The New Avengers ",0.0, 35000));
     
        System.out.print("Masukkan nama pembeli: ");
        String nama = input.nextLine();        
        Pembeli pembeli = new Pembeli(nama);
        
        double[] jamTayang = {12.30, 14.50, 17.15, 19.40, 22.05};
        System.out.println("\n---Daftar Tiket---");
        int no = 1;
        for (Tiket t : daftarTiket) {
            System.out.print(no++ + " . ");
            t.tampilkanInfo(); 
        }
        System.out.print("\nPilih nomor tiket: ");
        int pilihan = input.nextInt();
        System.out.print("Jumlah tiket: ");
        int jumlah = input.nextInt();
        System.out.print("Pilih waktu tayang: \n");
        for (int i = 0; i < jamTayang.length; i++) {
            System.out.println((i + 1) + ". " + formatJam.format(jamTayang[i]) + " WIB");
        }
        System.out.print("Masukkan pilihan waktu: ");
        int pilihWaktu = input.nextInt();
        double waktu = jamTayang[pilihWaktu - 1];

        Tiket tiketDipilih = daftarTiket.get(pilihan - 1);
        double total = tiketDipilih.harga() * jumlah;

            System.out.println("\n---Struk Pembelian--- ");
            System.out.println("Nama Pembeli: " + pembeli.nama());
            tiketDipilih.tampilkanInfo();
            System.out.println("Harga: Rp. " + tiketDipilih.harga());
            System.out.println("Jumlah Beli: " + jumlah);
            System.out.println("Jam Tayang: " + formatJam.format(waktu)+ " WIB");
            System.out.println("Total Pembayaran: Rp. " + total);
            System.out.println("\nTerima kasih sudah membeli tiket bioskop disini! ");
        } 
    }
