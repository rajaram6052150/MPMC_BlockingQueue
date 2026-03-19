import java.util.LinkedList;
import java.util.Queue;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.ReentrantLock;

public class BlockingQueueCustom<T> {

    private int capacity;
    private Queue<T> queue;
    private ReentrantLock lock;
    private Condition empty;
    private Condition full;

    public BlockingQueueCustom(int capacity) {
        this.capacity = capacity;
        this.queue = new LinkedList<>();
        this.lock = new ReentrantLock();
        this.empty = lock.newCondition();
        this.full = lock.newCondition();
    }

    public void put(T t) throws InterruptedException {
        lock.lock();
        try {
            while(queue.size() == capacity){
                System.out.println("Producer waiting");
                empty.await();
            }
            queue.add(t);
            full.signal();
        } finally {
            lock.unlock();
        }
    }

    public T take() throws InterruptedException {
        lock.lock();
        try {
            while(queue.size() == 0){
                System.out.println("Consumer waiting");
                full.await();
            }
            T t = queue.poll();
            empty.signal();
            return t;
        } finally {
            lock.unlock();
        }
    }
}