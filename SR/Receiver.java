
import java.net.*;

class Receiver {
    public static void main(String[] args) throws Exception {
        DatagramSocket ds = new DatagramSocket(5000);
        boolean[] received = new boolean[5];
        boolean lost = false;
        int count = 0;

        System.out.println("Receiver Started");

        while (count < 5) {
            byte[] b = new byte[100];
            DatagramPacket p = new DatagramPacket(b, b.length);
            ds.receive(p);

            int seq = b[0];

            if (seq == 2 && !lost) {
                lost = true;
                System.out.println("Frame 2 Lost!");
                continue;
            }

            if (!received[seq]) {
                received[seq] = true;
                count++;
                System.out.println("Received and buffered: " + seq);
            }

            byte[] ack = {(byte) seq};
            ds.send(new DatagramPacket(ack, 1,
                p.getAddress(), p.getPort()));
        }

        System.out.println("All frames received!");
        ds.close();
    }
}
