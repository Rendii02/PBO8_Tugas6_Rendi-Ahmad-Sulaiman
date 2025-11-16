package no1pertemuan6;
public class No1pertemuan6 {

    public static void main(String[] args) {
        System.out.println("3 variasi syntak untuk membuat suatu array bertipe data integer ");

        int[] arrayVarian1 = new int[4];
        arrayVarian1[0] = 7;
        arrayVarian1[1] = 14;

        System.out.println("\nVariasi 1");
        System.out.println("Index ke 0: " + arrayVarian1[0]);
        System.out.println("----------------------------------------");


        int[] arrayVarian2 = {1, 2, 3, 4, 5};

        System.out.println("\nVariasi 2");
        System.out.println("Index ke 4: " + arrayVarian2[4]);
        System.out.println("Panjang Array: " + arrayVarian2.length);
        System.out.println("----------------------------------------");

        int[] arrayVarian3 = new int[] {10, 20, 30};

        System.out.println("\nVariasi 3");
        System.out.println("Elemen 1: " + arrayVarian3[1]);
        System.out.println("----------------------------------------");
    }
    
}
