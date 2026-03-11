/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pkg121_kuis_pbo_g.reservasi;

/**
 *
 * @author Lab Informatika
 */
public class Tamu {
    private int NIK;
    private String Nama;
    private int NomorTelefon;


    public Tamu(int NIK, String Nama, int NomorTelefon){
        this.NIK = NIK;
        this.Nama = Nama;
        this.NomorTelefon= NomorTelefon;
    }
    
    public String getInfoTamu(){
        return Nama + " | " + NIK + " | " + NomorTelefon;
    }
}
