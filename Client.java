import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;

public class Client {
    public static void main(String[] args) {
        try {
            // Get the registry from the server (localhost if running on the same machine)
            Registry registry = LocateRegistry.getRegistry("localhost", 1099);

            // Look up the remote object by name
            Hello stub = (Hello) registry.lookup("HelloRemote");

            // Call the remote method
            String response = stub.sayHello();

            System.out.println("Response from Server: " + response);
        } catch (Exception e) {
            System.err.println("Client exception: " + e.toString());
            e.printStackTrace();
        }
    }
}