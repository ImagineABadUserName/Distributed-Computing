import java.rmi.Naming;

public class ConsumerClient {
    public static void main(String[] args) {
        try {
            BufferInterface buffer = (BufferInterface) Naming.lookup("rmi://localhost/DistributedBuffer");
            for (int i = 1; i <= 10; i++) {
                int val = buffer.get();
                System.out.println("Consumer received: " + val);
                Thread.sleep(1500); // Consuming slow
            }
        } catch (Exception e) { e.printStackTrace(); }
    }
}