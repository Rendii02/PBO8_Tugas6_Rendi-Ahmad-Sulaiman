package no8pertemuan6;
public class No8pertemuan6 {
    private static class WorkerRunnable implements Runnable {
        private String threadName;
        public WorkerRunnable(String name) {
            this.threadName = name;
            System.out.println(threadName + " dibuat.");
        }
        @Override
        public void run() {
            System.out.println(threadName + " sedang berjalan...");
            
            try {
                Thread.sleep(50); 
            } catch (InterruptedException e) {
                System.out.println(threadName + " terinterupsi.");
            }
            
            System.out.println(threadName + " selesai.");
        }
    }
    // ------------------------------------

    public static void main(String[] args) {
        
        System.out.println("--- Proses Multithreading Dimulai ---");
        System.out.println("Thread Utama (Main Thread) mulai berjalan.");
        
        int jumlahThread = 100; 

        for (int i = 1; i <= jumlahThread; i++) {
            WorkerRunnable worker = new WorkerRunnable("Thread Anak-" + i);
            Thread threadAnak = new Thread(worker);
            threadAnak.start();
        }
        
        System.out.println("-------------------------------------");
        System.out.println("Semua " + jumlahThread + " Thread Anak telah dipicu.");
        System.out.println("Thread Utama (Main Thread) selesai.");
        System.out.println("--- Proses Multithreading Selesai Dipicu ---");
    }
    
}
