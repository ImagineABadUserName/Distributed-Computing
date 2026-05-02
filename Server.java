import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;

public class Server {
    public static void main(String[] args) {
        try {
            // Create the remote object
            HelloImpl obj = new HelloImpl();

            // Create/Start the RMI registry on port 1099
            Registry registry = LocateRegistry.createRegistry(1099);

            // Bind the remote object (stub) in the registry with a name
            registry.rebind("HelloRemote", obj);

            System.out.println("Server is ready and running...");
        } catch (Exception e) {
            System.err.println("Server exception: " + e.toString());
            e.printStackTrace();
        }
    }
}