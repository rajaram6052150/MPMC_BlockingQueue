import java.util.concurrent.BlockingQueue;

public class Consumer implements Runnable{
    public BlockingQueue queue;
    int opsPerThread = 1_000_000;

    public Consumer(BlockingQueue queue) {
        this.queue = queue;
    }

//    public void run(){
//        while(true){
//            System.out.println("Consumed " + queue.poll());
//        }
//    }

    public void run(){
        for (int i = 0; i < opsPerThread; i++) {
            try{
                queue.take();
            }
            catch (InterruptedException e){
                e.printStackTrace();
            }
        }
    }
}

