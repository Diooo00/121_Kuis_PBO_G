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
public abstract class Reservasi {
    protected String KodeReservasi;
    protected Tamu tamu;
    protected int LamaMenginap;
    
    public Reservasi(String KodeBooking, Tamu tamu, int LamaMenginap) throws DataTidakValidException{
        if(LamaMenginap <= 0){
            throw new DataTidakValidException("Total Malam Menginap Tidak Boleh Nol/Negatif");
        }
        if(!KodeBooking.startsWith("HTL")){
            throw new DataTidakValidException("Kode Booking Wajib Diawali dengan 'HTL'");
        }
        
        this.KodeReservasi = KodeBooking;
        this.tamu = tamu;
        this.LamaMenginap = LamaMenginap;
    }
    
    public abstract double hitungTotalTagihan();
    
    public String getKodeReservasi(){
        return KodeReservasi;
    }
    public Tamu getTamu(){
        return tamu;
    }
}
