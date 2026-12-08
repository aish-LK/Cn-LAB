
import java.net.*;

class Receiver {
    public static void main(String[] args) throws Exception {
        DatagramSocket ds = new DatagramSocket(5000);
        int expected = 0;
        boolean lost = false;

        System.out.println("Receiver Started");

        while (expected < 5) {
            byte[] b = new byte[100];
            DatagramPacket p = new DatagramPacket(b, b.length);
            ds.receive(p);

            int seq = b[0];

            if (seq == 2 && !lost) {
                lost = true;
                System.out.println("Frame 2 Lost!");
                continue;
            }

            if (seq == expected) {
                System.out.println("Received: " + seq);
                expected++;
            } else {
                System.out.println("Discarded: " + seq);
            }

            byte[] ack = {(byte)(expected - 1)};
            ds.send(new DatagramPacket(ack, 1,
                p.getAddress(), p.getPort()));
        }
        ds.close();
    }
}
