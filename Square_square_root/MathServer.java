
import java.rmi.Naming;
import java.rmi.registry.LocateRegistry;

public class MathServer {
    public static void main(String[] args) {
        try {
            // Start the RMI registry on port 1099
            LocateRegistry.createRegistry(1099);
            
            MathImpl mathService = new MathImpl();
            
            // Bind the remote object in the registry with a name
            Naming.rebind("MathService", mathService);
            
            System.out.println("Math RPC Server is ready and running...");
        } catch (Exception e) {
            System.err.println("Server Exception: " + e.toString());
            e.printStackTrace();
        }
    }
}