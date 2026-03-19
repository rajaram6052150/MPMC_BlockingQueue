import java.util.concurrent.BlockingQueue;
import java.util.logging.Logger;

public class Producer implements Runnable {
    public BlockingQueue<String> queue;
    Logger logger = Logger.getLogger(Producer.class.getName());
    int opsPerThread = 1_000_000;

    public Producer(BlockingQueue<String> queue) {
        this.queue = queue;
    }

    public void run(){
        for (int i = 0 ; i < opsPerThread ; i++){
            try{
                queue.put("log " + i);
            }
            catch (InterruptedException e){
                e.printStackTrace();
            }
        }
    }
}



