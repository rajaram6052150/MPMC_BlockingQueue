import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.logging.Logger;
import java.net.DatagramPacket.*;

class Main{

    public static void main(String[] args){
        Logger logger = Logger.getLogger(Main.class.getName());
        ExecutorService executor = Executors.newFixedThreadPool(10);
        ProducerConsumer pc = new ProducerConsumer(5);
        int port = 1234;

        byte[] buffer = new byte[65535];

        for (int i = 0 ; i < 5 ; i++){
            executor.submit(()->{
                while (true){
                    System.out.println("Consumed " + pc.dequeue());
                }
            });
        }

        while (true){
            try(DatagramSocket socket = new DatagramSocket(port)){
                DatagramPacket packet = new  DatagramPacket(buffer , buffer.length);
                socket.receive(packet);

                String message = new String(packet.getData(), 0, packet.getLength());

                executor.submit(()->{
                    pc.enqueue(message);
                    System.out.println("Produced " + message);
                });
            }
            catch (Exception e){
                logger.info("Server failed" + e.getMessage());
            }
        }
    }
}