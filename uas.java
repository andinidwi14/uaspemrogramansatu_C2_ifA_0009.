import java.util.Scanner;

public class uas {
    Scanner sc = new Scanner(System.in);
    String[] namaPenyewa = new String[10];
    String[] jenisKendaraan = new String[10];
    double[] jumlahHari = new double[10];
    String[] totalBiaya = new String[10];
    String[] kategori = new String[10];
    boolean dataDisimpan = false;

public void PilihMenu(){
    System.out.println("MENU PROGRAM");
    System.out.println("1. Masukkan Data Penyewa");
    System.out.println("2. Tampilkan Semua data penyewa");
    System.out.println("3. Ringkasan Rental");
    System.out.println("4. Keluar Program");
    System.out.println("Pilih Menu 1-4");
}
public int inputPilihan(){
    try {
        int pilihan = sc.nextInt();
        sc.nextLine();
        return pilihan;
    } catch (Exception e) {
        sc.nextLine();
        return -1;
    }
}
public void Inputdatapenyewa(){
    System.out.println("Input Data Penyewa");
    for (int i = 0; i < 10; i++){
        System.out.println("Masukkan Nama Penyewa ");
        namaPenyewa[i] = sc.nextLine();
        System.out.println("Masukkan Jenis Kendaraan");
        kategori [i] = sc.nextLine();
        System.out.println("Masukkan Jumlah Hari Sewa");
        jumlahHari [i] = sc.nextDouble();
        totalBiaya[i] = sc.nextLine();
        try {
            jenisKendaraan[i] = sc.nextLine();
            jumlahHari[i] = sc.nextDouble();
            sc.nextLine();
        } catch (Exception e) {
            System.out.println("Input nilai tidak valid. Masukkan Nma Kendaraan.");
            sc.nextLine();
            System.out.println("Masukkan Jenis Kendaraan (Motor,Mobil,Minibus");
            System.out.println("masukkan jumlah hari sewa");
            i--;
        }        
    }
    
    dataDisimpan = true;
    System.out.println("Data penyewa berhasil disimpan");
} 
public void tampilkanSemuaData(){
    System.out.println("Hasil Data");
    if (!dataDisimpan) {
        System.out.println("Data Belum tersedia silahkan input dahulu");
        return;
    }else{
        for (int i = 0 ; i < 10; i++);
        System.out.println("penyewa ke-" );
    }
}
public void hitungBiaya() {
    String motor, mobil, minibus;
    Scanner ns = new Scanner(System.in);
    switch (jenisKendaraan) {
        case 1:
           System.out.println("motor"); 
            break;
        case 2:
           System.out.println("mobil"); 
            break;
        case 3:
           System.out.println("minibus"); 
            break;
    
        default:
            break;
    }
}     
public static void main(String[] args) {
     obj = new sewa();
    int pilihan;

    switch (pilihan) {
        case 1:
            obj.namaPenyewa();
            break;
        case 2:
            obj.jenisKendaraan();
            break;
        case 3:
            obj.jumlahHari();
            break;
        case 4:
            obj.totalBiaya();
            break;
        case 5:
            obj.kategori();
            break;
        default:
            break;
    }
    

}
}
