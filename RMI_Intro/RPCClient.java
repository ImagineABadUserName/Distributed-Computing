import java.rmi.Naming;
import java.util.Scanner;

public class RPCClient {
    public static void main(String[] args) {
        try {
            // Look up the remote object from the RMI registry
            HelloInterface stub = (HelloInterface) Naming.lookup("rmi://localhost/HelloService");

            // Get user input
            Scanner sc = new Scanner(System.in);
            System.out.print("Enter your name: ");
            String name = sc.nextLine();

            // Call the remote method
            String response = stub.sayHello(name);

            // Print the response from the server
            System.out.println("Response from Server: " + response);
            sc.close();
        } catch (Exception e) {
            System.out.println("Client Error: " + e.getMessage());
        }
    }
}