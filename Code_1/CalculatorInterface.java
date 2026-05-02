import java.rmi.Remote;
import java.rmi.RemoteException;

public interface CalculatorInterface extends Remote {
    // The client will send a string like "2345 4332 *"
    String compute(String expression) throws RemoteException;
}