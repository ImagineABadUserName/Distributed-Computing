import java.rmi.Naming;
import java.util.Scanner;

public class RPCClient {
    public static void main(String[] args) {
        try {
            // Look up the remote object from the registry
            CalculatorInterface stub = (CalculatorInterface) Naming.lookup("rmi://localhost/ComputeService");
            
            Scanner sc = new Scanner(System.in);
            System.out.println("Enter calculation (e.g., 2345 4332 *): ");
            String input = sc.nextLine();
            
            // Invoke the remote method
            String response = stub.compute(input);
            
            System.out.println("Server Response -> " + response);
            
        } catch (Exception e) {
            System.out.println("Client Error: " + e.getMessage());
        }
    }
}