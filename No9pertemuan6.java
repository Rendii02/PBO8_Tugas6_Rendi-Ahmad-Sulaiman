package no9pertemuan6;
public class No9pertemuan6 {

    public static void main(String[] args) {
       
        int[] age = {12, 4, 5, 2, 6};
        
        System.out.println("Menampilkan Nilai Array age menggunakan 2 Perulangan ");
        
        System.out.println("\n1. Perulangan For Biasa");
        System.out.println("Digunakan untuk menampilkan nilai beserta posisi (indeks) array:");
        
        for (int i = 0; i < age.length; i++) {
            System.out.println("Indeks ke-" + i + ": " + age[i]);
        }
        
        System.out.println("\n 2. Perulangan For-Each");
        System.out.println("Digunakan untuk mendapatkan setiap elemen array secara langsung:");

        for (int value : age) {
            System.out.println("Nilai elemen: " + value);
        }
    }
    
}