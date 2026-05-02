import java.rmi.Naming;
import java.rmi.registry.LocateRegistry;

public class RPCServer {
    public static void main(String[] args) {
        try {
            // Start RMI registry on port 1099
            LocateRegistry.createRegistry(1099);
            
            CalculatorImpl calc = new CalculatorImpl();
            // Bind the object to the name "ComputeService"
            Naming.rebind("ComputeService", calc);
            
            System.out.println("RPC Server is running...");
        } catch (Exception e) {
            System.out.println("Server Error: " + e.getMessage());
        }
    }
}