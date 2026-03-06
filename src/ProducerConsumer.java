import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.logging.Logger;

public class ProducerConsumer {
    public BlockingQueue<String> queue;
    static Logger logger = Logger.getLogger(ProducerConsumer.class.getName());

    public ProducerConsumer(int size) {
        this.queue = new LinkedBlockingQueue<String>(size);
    }

    public void enqueue(String message) {
        try {
            queue.put(message);
        } catch (InterruptedException e) {
            logger.severe("Producer Issue" + e.getMessage());
        }
    }

    public String dequeue() {
        String message = null;
        try {
            message = queue.take();
        } catch (InterruptedException e) {
            logger.severe("Consumer Issue" + e.getMessage());
        }
        return message;
    }
}
