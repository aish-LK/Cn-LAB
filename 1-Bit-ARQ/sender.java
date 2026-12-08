
import java.net.*;
import java.util.*;

class Sender {
    public static void main(String[] args) throws Exception {
        DatagramSocket ds = new DatagramSocket();
        ds.setSoTimeout(2000);

        InetAddress ip = InetAddress.getByName("127.0.0.1");
        Scanner sc = new Scanner(System.in);

        int seq = 0;

        for (int i = 1; i <= 5; i++) {
            System.out.print("Enter frame " + i + ": ");
            String msg = sc.nextLine();

            byte[] text = msg.getBytes();
            byte[] data = new byte[text.length + 1];
            data[0] = (byte) seq;
            System.arraycopy(text, 0, data, 1, text.length);

            boolean acked = false;

            while (!acked) {
                ds.send(new DatagramPacket(data, data.length, ip, 5000));
                System.out.println("Sent frame: " + seq);

                try {
                    byte[] ack = new byte[1];
                    DatagramPacket p = new DatagramPacket(ack, 1);
                    ds.receive(p);

                    if (ack[0] == seq) {
                        System.out.println("ACK received: " + seq);
                        acked = true;
                    }
                } catch (SocketTimeoutException e) {
                    System.out.println("Timeout! Resending frame...");
                }
            }

            seq = 1 - seq;
        }

        ds.close();
    }
}
