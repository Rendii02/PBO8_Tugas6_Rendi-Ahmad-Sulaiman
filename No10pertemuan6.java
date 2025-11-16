package no10pertemuan6;
import java.util.ArrayList;
public class No10pertemuan6 {

    public static void main(String[] args) {
          ArrayList<Object> dataCampuran = new ArrayList<>();
        dataCampuran.add(19); 
        dataCampuran.add(0.2); 
        dataCampuran.add('C');
        dataCampuran.add("Java"); 
        dataCampuran.add(true); 
        System.out.println("Data yang tersimpan:");
        for (Object data : dataCampuran) {
            System.out.println("Nilai: " + data +  ", Tipe Data: " + data.getClass().getSimpleName());
        }
    }
    
}
