/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package pkg121_kuis_pbo_g;

import pkg121_kuis_pbo_g.reservasi.*;
import pkg121_kuis_pbo_g.exception.DataTidakValidException;
import java.util.InputMismatchException;
import java.util.Scanner;

/**
 *
 * @author Lab Informatika
 */
public class Main {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        Reservasi[] antrean = new Reservasi[100];
        int jumlahPengunjung = 0;
        boolean isRunning = true;
        
        System.out.println("===Resepsionis OOP Hotel===");
        
        while(isRunning && jumlahPengunjung < 100){
            System.out.println("\n---Input Data Tamu Ke-" + (jumlahPengunjung + 1) + "---");
            
            try{
                System.out.println("Kode Reservasi    : ");
                String kode = input.nextLine();
                
                System.out.println("NIK Tamu          : ");
                int nik = input.nextInt();
                input.nextLine();
                
                System.out.println("Nama Lengkap Tamu : ");
                String Nama = input.nextLine();
                
                System.out.println("Nomor Telefon     : ");
                int telefon = input.nextInt();
                input.nextLine();

                
                System.out.println("Lama Menginap     : ");
                int lama = input.nextInt();
                input.nextLine();

                
                System.out.println("Jenis Kamar (1=Std, 2=Dlx, 3=Suite) : ");
                int jenis = input.nextInt();
                input.nextLine();

                
                Tamu tamu = new Tamu(nik, Nama, telefon);
                
                if (jenis == 1) {
                    antrean[jumlahPengunjung] = new KamarStandar(kode, tamu, lama);
                }else if(jenis == 2){
                    antrean[jumlahPengunjung] = new KamarDeluxe(kode, tamu, lama);
                }else if(jenis == 3){
                    antrean[jumlahPengunjung] = new KamarSuite(kode, tamu, lama);
                }else{
                    throw new DataTidakValidException("Pilihan Jenis Kamar Tidak Tersedia.");
                }
                
                jumlahPengunjung++;
                System.out.println("[INFO] Reservasi Berhasil Didaftarkan");
                
            }catch(DataTidakValidException e){
                System.out.println("\n[DITOLAK]" + e.getMessage());
                
            }catch(InputMismatchException e){
                System.out.println("\n[FATAL ERROR] Input NIK/Lama Menginap/Jenis Kamar Harus Berupa Angka!");
                input.nextLine();
                
            }catch(Exception e){
                System.out.println("[FATAL ERROR] Kesalahan Sistem Tidak Terduga");
                input.nextLine();
            }
            
            System.out.println("\nBuat Reservasi Lain? (y/n) :");
            if(input.nextLine().equalsIgnoreCase("n")){
                isRunning = false;
            }
        }
        
        System.out.println("\n============================");
        System.out.println("      Rekapitulasi Data       ");
        System.out.println("\n============================");
        
        if(jumlahPengunjung == 0){
            System.out.println("Belum Ada Reservasi Terdaftar");
        }else{
            for(int i=0;i<jumlahPengunjung;i++){
                Reservasi r = antrean[i];
                
                System.out.println("Kode Reservasi : " + r.getKodeReservasi());
                System.out.println("Atas Nama      : " + r.getTamu().getInfoTamu());
                System.out.println("Total Tagihan  : " + r.hitungTotalTagihan());
                
                if(r instanceof LayananEksklusif){
                    LayananEksklusif fasilitas = (LayananEksklusif)r;
                    System.out.println("Fasilitas : " + fasilitas.getFasilitas());
                }
                System.out.println("\n----------------------------");
            }
        }
        System.out.println("Sesi Diakhiri.");
        input.close();
    }
}
