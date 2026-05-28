import java.rmi.Remote;
import java.rmi.RemoteException;

public interface HelloInterface extends Remote {
    // Every remote method must throw RemoteException
    String sayHello(String name) throws RemoteException;
}