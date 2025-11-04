public class TestFIFO {
    public static void main(String[] args) {
        Semaphore sem = new Semaphore(2);  // two resources available

        Runnable task = () -> {
            try {
                sem.acquire();
                System.out.println(Thread.currentThread().getName() + " entered critical section");
                Thread.sleep(1000); // simulate work
                System.out.println(Thread.currentThread().getName() + " leaving");
                sem.release();
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        };

        // Create 5 threads (T1–T5)
        for (int i = 1; i <= 5; i++) {
            new Thread(task, "T" + i).start();
        }
    }
}
