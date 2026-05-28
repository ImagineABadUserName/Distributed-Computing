import java.rmi.RemoteException;
import java.rmi.server.UnicastRemoteObject;
import java.util.LinkedList;

public class BufferImpl extends UnicastRemoteObject implements BufferInterface {
    private LinkedList<Integer> buffer = new LinkedList<>();
    private final int LIMIT = 5;

    protected BufferImpl() throws RemoteException { super(); }

    @Override
    public synchronized void put(int item) throws RemoteException, InterruptedException {
        while (buffer.size() == LIMIT) {
            System.out.println("Server: Buffer full. Producer must wait.");
            wait();
        }
        buffer.add(item);
        System.out.println("Server: Added " + item);
        notifyAll();
    }

    @Override
    public synchronized int get() throws RemoteException, InterruptedException {
        while (buffer.isEmpty()) {
            System.out.println("Server: Buffer empty. Consumer must wait.");
            wait();
        }
        int val = buffer.removeFirst();
        System.out.println("Server: Removed " + val);
        notifyAll();
        return val;
    }
}