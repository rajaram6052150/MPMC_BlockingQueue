import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.*;
import java.util.logging.Logger;

class Main{

    public static void main(String[] args) throws Exception{
        Logger logger = Logger.getLogger(Main.class.getName());
        //ExecutorService executor = Executors.newFixedThreadPool(10);

        BlockingQueue<String> queue = new LinkedBlockingQueue<>(2048);
        int port = 1234;

//        for (int i = 0 ; i < 3 ; i++){
//            Thread T = new Thread(()->{
//                while (true){
//                    try {
//                        System.out.println("Consumed " + pc.take());
//                    }
//                    catch (InterruptedException e) {
//                        logger.severe(e.getMessage());
//                    }
//                }
//            });
//            T.start();
//        }
//
//        try{
//            DatagramSocket socket = new DatagramSocket(port);
//            for (int i = 0 ; i < 3 ; i++){
//
//                Thread T = new Thread(()->{
////                    while (true){
////                        byte[] buf = new byte[65535];
////                        try {
////                            DatagramPacket packet = new DatagramPacket(buf, buf.length);
////                            socket.receive(packet);
////                            String msg  = new String(packet.getData(), 0, packet.getLength());
////                            pc.put(msg);
////                            System.out.println("Produced " + msg);
////                        }
////                        catch (Exception e){
////                            logger.severe(e.getMessage());
////                        }
////                    }
//                });
//                T.start();
//            }
//        }
//        catch (Exception e){
//            logger.info("Server failed" + e.getMessage());
//        }

        int opsPerThread = 1_000_000;
        List<Thread> threads = new ArrayList<Thread>();


        for (int i = 0 ; i < 3 ; i++){
            Thread t = new Thread(new Consumer(queue));
            threads.add(t);
        }

        for (int i = 0 ; i < 3 ; i++){
            Thread t = new Thread(new Producer(queue));
            threads.add(t);
        }

        long start = System.nanoTime();

        for (Thread t : threads) {
            t.start();
        }

        for (Thread t : threads) {
            t.join();
        }

        long end = System.nanoTime();
        long totalOps = 3 * opsPerThread;
        double seconds = (end - start) / 1_000_000_000.0;
        System.out.println("Throughput " + (totalOps / seconds) );

    }
}



