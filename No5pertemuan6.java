package no5pertemuan6;
import java.util.Scanner;
public class No5pertemuan6 {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Masukkan jumlah baris (m): ");
        int m = input.nextInt();
        System.out.print("Masukkan jumlah kolom (n): ");
        int n = input.nextInt();

        int[][] A = new int[m][n];
        int[][] B = new int[m][n];
        int[][] C = new int[m][n];

        System.out.println("\nMasukkan elemen Matriks A:");
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                // Input A
                System.out.printf("A[%d][%d]: ", i, j);
                A[i][j] = input.nextInt();
            }
        }

        System.out.println("\nMasukkan elemen Matriks B:");
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                // Input B
                System.out.printf("B[%d][%d]: ", i, j);
                B[i][j] = input.nextInt();
                
                // Penjumlahan langsung
                C[i][j] = A[i][j] + B[i][j];
            }
        }
        System.out.println("\nHasil Penjumlahan Matriks A + B:");
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                System.out.printf("%5d", C[i][j]);
            }
            System.out.println(); 
        }
    }
    
}
