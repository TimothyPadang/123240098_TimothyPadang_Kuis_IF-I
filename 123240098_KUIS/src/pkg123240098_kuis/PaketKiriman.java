/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pkg123240098_kuis;

/**
 *
 * @author Lab Informatika
 */
public abstract class PaketKiriman {
    protected String namaPaket;
    protected int ongkirDasar;
    protected int hargaPaket;
    protected Pengirim pengirim;
    
    public PaketKiriman(String namaPaket,int hargaPaket , Pengirim pengirim)
        throws DataKirimTidakValidException{
        if(hargaPaket <= 0){
            throw new
                DataKirimTidakValidException("Harga Paket harus lebih dari 0!");
        }
        this.namaPaket = namaPaket;
        this.hargaPaket = hargaPaket;
//        this.ongkirDasar = ongkirDasar;
        this.pengirim = pengirim;
    }
    
    public Pengirim getPengirim(){
        return pengirim;
    }
    
    public abstract int hitungTotalOngkir();
}

