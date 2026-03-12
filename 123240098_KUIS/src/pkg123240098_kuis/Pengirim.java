/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pkg123240098_kuis;

/**
 *
 * @author Lab Informatika
 */
public class Pengirim {
    private static int counter =1;
    private String idPengirim;
    private String nama;
      String paket;
      String ongkir;
    
    public Pengirim(String nama){
        this.idPengirim = String.format("P%03d", counter++);
        this.nama=nama;
    }
    public String getNama(){
        return nama;
    }

    String getPaket() {
      
        return paket;
    }

    String getOngkir() {
       return ongkir;
    }

    
  
    
}