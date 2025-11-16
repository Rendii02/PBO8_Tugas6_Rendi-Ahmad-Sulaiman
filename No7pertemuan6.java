package no7pertemuan6;
public class No7pertemuan6 {
 public static class MyNewThread extends Thread {

        private String threadName;

        public MyNewThread(String name) {
            this.threadName = name;
            System.out.println("Membuat Thread baru: " + threadName);
        }
        @Override
        public void run() {
            System.out.println("\nMemulai eksekusi Thread: " + threadName);

            try {
                for (int i = 3; i > 0; i--) {
                    System.out.println("[Thread " + threadName + "]: Hitungan " + i);
                    Thread.sleep(800); 
                }
            } catch (InterruptedException e) {
                System.out.println("Thread " + threadName + " terinterupsi.");
            }

            System.out.println("Thread " + threadName + " selesai.");
        }
    }
    public static void main(String[] args) {
        System.out.println("--- Program Utama (Main Thread) Dimulai ---");

        MyNewThread threadA = new MyNewThread("Pencacah-A");
        MyNewThread threadB = new MyNewThread("Pencacah-B");

        System.out.println("Thread Utama: Objek-objek sudah dibuat.");

        threadA.start(); 
        threadB.start(); 
        
        System.out.println("Pesan dari Thread Utama: Kedua Thread anak sudah di-start() dan berjalan secara paralel.");
        
        System.out.println("\n--- Program Utama (Main Thread) Selesai ---");
    }
}