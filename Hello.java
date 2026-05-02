import java.rmi.Remote;
import java.rmi.RemoteException;

// This is the remote interface that defines the method to be called remotely.
public interface Hello extends Remote {
    String sayHello() throws RemoteException;
}