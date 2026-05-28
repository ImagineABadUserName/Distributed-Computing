import java.rmi.Remote;
import java.rmi.RemoteException;

public interface BufferInterface extends Remote {
    void put(int item) throws RemoteException, InterruptedException;
    int get() throws RemoteException, InterruptedException;
}