import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.util.Scanner;

public class MulticastSender {
    public static void main(String[] args) {
        String groupAddress = "230.0.0.0";
        int port = 4446;

        try {
            DatagramSocket socket = new DatagramSocket();
            InetAddress group = InetAddress.getByName(groupAddress);
            Scanner scanner = new Scanner(System.in);

            System.out.println("Multicast Sender Started.");
            System.out.println("Type messages to send to the group (type 'exit' to quit):");

            while (true) {
                String message = scanner.nextLine();
                byte[] buffer = message.getBytes();

                // Create a packet addressed to the multicast group
                DatagramPacket packet = new DatagramPacket(buffer, buffer.length, group, port);
                
                // Send the packet
                socket.send(packet);

                if ("exit".equalsIgnoreCase(message)) {
                    break;
                }
            }

            socket.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}