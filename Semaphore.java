import java.util.LinkedList;
import java.util.Queue;

public class Semaphore {
    private int value;
    private final Queue<Thread> waitingThreads = new LinkedList<>();

    public Semaphore(int initial) {
        value = initial;
    }

    public void acquire() throws InterruptedException {
        synchronized (this) {
            Thread current = Thread.currentThread();
            waitingThreads.offer(current);

            while (waitingThreads.peek() != current || value == 0) {
                wait();
            }

            waitingThreads.poll();
            value--;
        }
    }

    public void release() {
        synchronized (this) {
            value++;
            notifyAll(); 
        }
    }
}
