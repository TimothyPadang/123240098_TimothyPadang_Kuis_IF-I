/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package pkg123240098_kuis;

/**
 *
 * @author Lab Informatika
 */

import java.util.Scanner;

public class Main {

   
    public static void main(String[] args) {
     Scanner input = new Scanner(System.in);
     
     PaketKiriman[] daftarKiriman = new PaketKiriman[100];
     int jumlahKiriman = 0;
     
     while(true){
         System.out.println("=== SISTEM PENGIRIMAN PAKET - JasaKirimKita ===");
         System.out.println("1. Tambah Pengiriman");
         System.out.println("2. Keluar");
         System.out.println("Pilih menu: ");
         int menu = input.nextInt();
         input.nextLine();
         
         if(menu == 1){
             try {
                 System.out.println("Nama Pengirim : ");
                 String nama= input.nextLine();
//                 System.out.println("Harga Paket/barang : ");
//                 String barang = input.nextLine();
//                 if(!barang.matches("\\d+")){
//                     System.out.println("Harga Paket/Barang harus berupa angka!");
//                     continue;
//                 }
//                 
//                 Pengirim pengirim = new Pengirim(nama, barang);
                 Pengirim pengirim = new Pengirim(nama);
                 System.out.println("Harga Paket/Barang: ");
                 int harga = input.nextInt();
                 System.out.println("Ongkos Kirim Dasar: ");
                 int ongkir = input.nextInt();
                 
                 System.out.println("Jenis Penririman (1. Regular / 2. Ekspres / 3. SameDay): ");
                 int jenis = input.nextInt();
                 PaketKiriman kirim;
                 
                 
                 if(jenis == 1){
                     kirim = new KirimRegular(harga, pengirim);
                 }
                 else if(jenis == 2){
                 kirim = new KirimEkspres(harga , pengirim);
                 }else{
                 kirim = new KirimSameDay(harga, pengirim);
                 }
                 
                 daftarKiriman[jumlahKiriman] = kirim;
                 jumlahKiriman++;
                 System.out.println("Pengiriman berhasil ditambahkan");
             }catch(Exception e){
                 System.out.println("Error: "+ e.getMessage());
             }
         }else if(menu == 2){
             System.out.println("======= REKAP PENGIRIMAN =======");
             if(jumlahKiriman == 0){
                 System.out.println("Belum ada pengiriman");
             }
             
             for(int i=0; i<jumlahKiriman;i++){
                 PaketKiriman k = daftarKiriman[i];
                 System.out.println("Pengirim : " + k.getPengirim().getNama());
                 System.out.println("Paket    : " + k.getPengirim().getPaket());
                 System.out.println("Total ongkir : " + k.getPengirim().getOngkir());
                 System.out.println("Diskon ongkir : " + k.getPengirim().getOngkir());
                 System.out.println("---------------------------------------------------");
             }
             System.out.println("============================================================");
             System.out.println("terima kasih");
             break;
         }else{
             System.out.println("Menu tidak tersedia!");
         }
     
     }
    }
    
}
