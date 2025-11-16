package no2pertemuan6;
import java.util.Arrays;
public class No2pertemuan6 {

    public static void main(String[] args) {
        // Array yang diketahui
        String[] mobil = {"tesla", "suzuki", "civic", "mazda", "bmw"};
        String nilaiLama = "suzuki";
        String nilaiBaru = "ferrari";
        int indeksDitemukan = -1;
        
        System.out.println("Array Awal: " + Arrays.toString(mobil));
        
        
        for (int i = 0; i < mobil.length; i++) {
            if (mobil[i].equalsIgnoreCase(nilaiLama)) {
                indeksDitemukan = i;
                break;
            }
        }
        
        if (indeksDitemukan != -1) {
            
            mobil[indeksDitemukan] = nilaiBaru;
            
            System.out.println("\nBerhasil mengubah nilai array:");
            System.out.println("  - Indeks yang diubah: " + indeksDitemukan);
            System.out.println("  - Nilai indeks tersebut diubah dari '" + nilaiLama + "' menjadi '" + nilaiBaru + "'");
            System.out.println("  - Array Akhir: " + Arrays.toString(mobil));
            
        } else {
            System.out.println("\n⚠️ Nilai '" + nilaiLama + "' tidak ditemukan dalam array.");
        }
    }
    
}
