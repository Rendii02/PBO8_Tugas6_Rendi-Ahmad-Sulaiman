package no4pertemuan6;
import java.util.Scanner;
public class No4pertemuan6 {

    public static void main(String[] args) {
         Scanner input = new Scanner(System.in);
         
        System.out.print("Masukkan jumlah mahasiswa (N): ");
        int N = input.nextInt();
        input.nextLine(); 

        String[] namaMahasiswa = new String[N];
        int[] nilaiMahasiswa = new int[N];

        System.out.println("\n Input Data " + N + " Mahasiswa ");
        for (int i = 0; i < N; i++) {
            System.out.println("Mahasiswa ke-" + (i + 1));
            
            System.out.print("  Masukkan Nama: ");
            namaMahasiswa[i] = input.nextLine();
            
            System.out.print("  Masukkan Nilai: ");
            nilaiMahasiswa[i] = input.nextInt();
            input.nextLine(); 
        }

        System.out.println("\n==================================");
        System.out.println("       Daftar Nilai Mahasiswa");
        System.out.println("==================================");
        System.out.printf("| %-3s | %-18s | %-5s | %-12s |\n", "No", "Nama", "Nilai", "Status");
        System.out.println("------------------------------------------------------");

        for (int i = 0; i < N; i++) {
            String status;
            if (nilaiMahasiswa[i] > 50) {
                status = "Lulus";
            } else {
                status = "Tidak Lulus";
            }
            System.out.printf("| %-3d | %-18s | %-5d | %-12s |\n", 
                              (i + 1), namaMahasiswa[i], nilaiMahasiswa[i], status);
        }
        System.out.println("======================================================");

    }
    
}
