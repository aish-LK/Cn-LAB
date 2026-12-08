
import java.net.*;

class Receiver {
    public static void main(String[] args) throws Exception {
        DatagramSocket ds = new DatagramSocket(5000);
        int expected = 0;

        System.out.println("Receiver waiting...");

        while (true) {
            byte[] data = new byte[100];
            DatagramPacket p = new DatagramPacket(data, data.length);
            ds.receive(p);

            int seq = data[0];

            if (seq == expected) {
                System.out.println("Received: " +
                    new String(data, 1, p.getLength() - 1));
                expected = 1 - expected;
            } else {
                System.out.println("Duplicate frame received");
            }

            byte[] ack = {(byte)(1 - expected)};
            ds.send(new DatagramPacket(
                ack, 1, p.getAddress(), p.getPort()));
        }
    }
}
