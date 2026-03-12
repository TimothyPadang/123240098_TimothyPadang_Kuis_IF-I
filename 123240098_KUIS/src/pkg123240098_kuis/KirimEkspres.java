/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pkg123240098_kuis;

/**
 *
 * @author Lab Informatika
 */
public class KirimEkspres extends PaketKiriman{
    public KirimEkspres(int hargaPaket, Pengirim pengirim)
            throws DataKirimTidakValidException{
            super("Kirim Ekspres", hargaPaket, pengirim);
    }
    
  

      @Override
   public int hitungTotalOngkir(){
       return hargaPaket + 5000;
   }
    
}
