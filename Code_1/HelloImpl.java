import java.rmi.RemoteException;
import java.rmi.server.UnicastRemoteObject;

public class HelloImpl extends UnicastRemoteObject implements HelloInterface {

    // Constructor must throw RemoteException because of the superclass
    protected HelloImpl() throws RemoteException {
        super();
    }

    @Override
    public String sayHello(String name) throws RemoteException {
        System.out.println("Server received request from: " + name);
        return "Hello " + name + "! This message is coming via RPC (RMI).";
    }
}