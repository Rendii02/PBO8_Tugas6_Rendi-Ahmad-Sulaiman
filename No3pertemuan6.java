package no3pertemuan6;
import java.util.Arrays;
import java.util.Scanner;
import java.util.OptionalInt;

public class No3pertemuan6 {

    public static void main(String[] args) {
          Scanner scanner = new Scanner(System.in);

        int[] dataArray;
        try {
            System.out.print("Masukkan elemen array, pisahkan dengan koma : ");
            String inputLine = scanner.nextLine();
            
           
            dataArray = Arrays.stream(inputLine.split(","))
                              .map(String::trim)
                              .mapToInt(Integer::parseInt)
                              .toArray();
            
        } catch (Exception e) {
            System.out.println(" Input tidak valid");
            return;
        }

        if (dataArray.length == 0) {
            System.out.println("Array kosong. Program dihentikan.");
            return;
        }
        
        System.out.println("\n Hasilnya");
        System.out.println("Array Input: " + Arrays.toString(dataArray));
        
        OptionalInt min = Arrays.stream(dataArray).min();
        OptionalInt max = Arrays.stream(dataArray).max();

        System.out.println("\n[b & c] Nilai Ekstrem:");
        System.out.println("Nilai Terbesar: " + max.getAsInt());
        System.out.println("Nilai Terkecil: " + min.getAsInt());

        long jumlahTotal = Arrays.stream(dataArray).sum();
        double rataRata = (double) jumlahTotal / dataArray.length;

        System.out.println("\n[d] Jumlah dan Rata-rata:");
        System.out.println("Jumlah Semua Elemen: " + jumlahTotal);
        System.out.printf("Nilai Rata-rata: %.2f\n", rataRata);

        long jumlahIndeksGanjil = 0;
        long jumlahIndeksGenap = 0;

        for (int i = 0; i < dataArray.length; i++) {
            if (i % 2 != 0) { 
                jumlahIndeksGanjil += dataArray[i];
            } else {
                jumlahIndeksGenap += dataArray[i];
            }
        }

        System.out.println("\n[e] Jumlah Elemen Indeks Ganjil: " + jumlahIndeksGanjil);
        System.out.println("[f] Jumlah Elemen Indeks Genap: " + jumlahIndeksGenap);

     
        long hasilPenjumlahanEf = jumlahIndeksGanjil + jumlahIndeksGenap;
        String statusGanjilGenap = (hasilPenjumlahanEf % 2 == 0) ? "GENAP" : "GANJIL";

        System.out.println("\n[g] Check Ganjil/Genap (e + f):");
        System.out.println("Total Penjumlahan (e + f): " + hasilPenjumlahanEf);
        System.out.println("Status Total Penjumlahan: *" + statusGanjilGenap + "*");

        Arrays.sort(dataArray);

        System.out.println("\n[h] Array Setelah Diurutkan (Ascending):");
        System.out.println(Arrays.toString(dataArray));
    }
    
}
