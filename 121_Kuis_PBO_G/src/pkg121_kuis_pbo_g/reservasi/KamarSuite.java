/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pkg121_kuis_pbo_g.reservasi;
import pkg121_kuis_pbo_g.exception.DataTidakValidException;


/**
 *
 * @author Lab Informatika
 */
public class KamarSuite extends Reservasi implements LayananEksklusif{
    public KamarSuite(String KodeBooking, Tamu tamu, int LamaMenginap) throws DataTidakValidException{
        super(KodeBooking, tamu, LamaMenginap);
    }
    
    @Override
    public String getFasilitas(){
        return "Sarapan Prasmanan & Akses Kolam Renang VIP";
    }
    
    @Override
    public double hitungTotalTagihan() {
        return LamaMenginap * 1000000;
    }
}
