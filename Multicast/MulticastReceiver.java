import java.net.DatagramPacket;
import java.net.InetAddress;
import java.net.MulticastSocket;
//
public class MulticastReceiver {
    public static void main(String[] args) {
        String groupAddress = "230.0.0.0"; // Multicast group IP
        int port = 4446;

        try {
            // Create a MulticastSocket bound to the port
            MulticastSocket socket = new MulticastSocket(port);
            InetAddress group = InetAddress.getByName(groupAddress);

            // Join the multicast group
            socket.joinGroup(group);
            System.out.println("Joined Multicast Group: " + groupAddress);
            System.out.println("Waiting for messages...");

            while (true) {
                byte[] buffer = new byte[256];
                DatagramPacket packet = new DatagramPacket(buffer, buffer.length);
                
                // Receive the packet
                socket.receive(packet);
                
                String received = new String(packet.getData(), 0, packet.getLength());
                System.out.println("Received: " + received);

                // Exit if message is "exit"
                if ("exit".equalsIgnoreCase(received)) {
                    System.out.println("Exiting group...");
                    break;
                }
            }

            socket.leaveGroup(group);
            socket.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}