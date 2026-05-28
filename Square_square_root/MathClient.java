
import java.rmi.Naming;
import java.util.Scanner;

public class MathClient {
    public static void main(String[] args) {
        try {
            // Look up the remote object
            MathInterface mathStub = (MathInterface) Naming.lookup("rmi://localhost/MathService");
            
            Scanner sc = new Scanner(System.in);
            System.out.print("Enter a number to calculate square and square root: ");
            double num = sc.nextDouble();
            sc.close();
            
            // Calling remote methods
            double squareResult = mathStub.calculateSquare(num);
            double rootResult = mathStub.calculateSquareRoot(num);
            
            System.out.println("--- Results from Server ---");
            System.out.println("Square of " + num + " is: " + squareResult);
            System.out.println("Square Root of " + num + " is: " + rootResult);
            
        } catch (Exception e) {
            System.err.println("Client Exception: " + e.toString());
            e.printStackTrace();
        }
    }
}
