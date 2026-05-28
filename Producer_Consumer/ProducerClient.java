import java.rmi.Naming;

public class ProducerClient {
    public static void main(String[] args) {
        try {
            BufferInterface buffer = (BufferInterface) Naming.lookup("rmi://localhost/DistributedBuffer");
            for (int i = 1; i <= 10; i++) {
                buffer.put(i);
                System.out.println("Producer sent: " + i);
                Thread.sleep(500); // Producing fast
            }
        } catch (Exception e) { e.printStackTrace(); }
    }
}