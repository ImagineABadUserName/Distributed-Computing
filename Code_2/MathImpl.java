
import java.rmi.RemoteException;
import java.rmi.server.UnicastRemoteObject;

public class MathImpl extends UnicastRemoteObject implements MathInterface {

    protected MathImpl() throws RemoteException {
        super();
    }

    @Override
    public double calculateSquare(double number) throws RemoteException {
        System.out.println("Server is calculating square of: " + number);
        return number * number;
    }

    @Override
    public double calculateSquareRoot(double number) throws RemoteException {
        System.out.println("Server is calculating square root of: " + number);
        return Math.sqrt(number);
    }
  
}
