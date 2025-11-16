package no6pertemuan6;
import java.util.InputMismatchException;
import java.util.Scanner;
public class No6pertemuan6 {

    public static void main(String[] args) {
       Scanner input = new Scanner(System.in);
        int jumlahBilangan;
   
        while (true) {
            try {
                System.out.print("Masukkan bilangan: ");
                jumlahBilangan = input.nextInt();
                
                if (jumlahBilangan <= 0) {
                    System.err.println("Jumlah bilangan harus lebih dari 0.");
                } else {
                    break; 
                }
            } catch (InputMismatchException e) {
                System.err.println("Input tidak valid!");
                input.next();
            }
        }

        double[] bilanganArray = new double[jumlahBilangan];
        double total = 0;

        System.out.println("\n--- Masukkan Bilangan ---");
        for (int i = 0; i < jumlahBilangan; i++) {
            while (true) {
                try {
                    System.out.printf("Masukkan bilangan ke-%d: ", (i + 1));
                    bilanganArray[i] = input.nextDouble(); 
                    total += bilanganArray[i];
                    break; 
                } catch (InputMismatchException e) {
                    System.err.println("Input tidak valid!");
                    input.next(); 
                }
            }
        }

        if (jumlahBilangan > 0) {
            double rataRata = total / jumlahBilangan;
            
            System.out.println("\n Hasil Perhitungan ");
            System.out.println("Total penjumlahan bilangan: " + total);
            System.out.printf("Nilai Rata-rata: %.2f\n", rataRata);
        }
        
    }
    
}
