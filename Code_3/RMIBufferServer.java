import java.rmi.Naming;
import java.rmi.registry.LocateRegistry;

public class RMIBufferServer {
    public static void main(String[] args) {
        try {
            LocateRegistry.createRegistry(1099);
            BufferImpl obj = new BufferImpl();
            Naming.rebind("DistributedBuffer", obj);
            System.out.println("Shared Buffer Server is ready.");
        } catch (Exception e) { e.printStackTrace(); }
    }
}