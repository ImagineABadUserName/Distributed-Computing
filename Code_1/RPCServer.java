import java.rmi.Naming;
import java.rmi.registry.LocateRegistry;

public class RPCServer {
    public static void main(String[] args) {
        try {
            // Start the RMI registry on port 1099
            LocateRegistry.createRegistry(1099);

            // Create the remote object
            HelloImpl obj = new HelloImpl();

            // Bind the remote object in the registry with a name
            Naming.rebind("HelloService", obj);

            System.out.println("RPC Server is running and waiting for clients...");
        } catch (Exception e) {
            System.out.println("Server Error: " + e.getMessage());
        }
    }
}