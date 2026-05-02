
import java.rmi.Remote;
import java.rmi.RemoteException;

public interface MathInterface extends Remote {
    double calculateSquare(double number) throws RemoteException;
    double calculateSquareRoot(double number) throws RemoteException;
}