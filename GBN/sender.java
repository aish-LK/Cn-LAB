
import java.net.*;

class Sender {
    public static void main(String[] args) throws Exception {
        DatagramSocket ds = new DatagramSocket();
        ds.setSoTimeout(2000);
        InetAddress ip = InetAddress.getByName("127.0.0.1");

        int base = 0, next = 0, window = 3;

        while (base < 5) {
            while (next < base + window && next < 5) {
                byte[] b = {(byte) next};
                ds.send(new DatagramPacket(b, 1, ip, 5000));
                System.out.println("Sent: " + next);
                next++;
            }

            try {
                byte[] a = new byte[1];
                DatagramPacket p = new DatagramPacket(a, 1);
                ds.receive(p);

                int ack = a[0];
                System.out.println("ACK: " + ack);
                if (ack >= base)
                    base = ack + 1;

            } catch (SocketTimeoutException e) {
                System.out.println("Timeout! Go Back N");
                next = base;
            }
        }

        System.out.println("Transmission Complete");
        ds.close();
    }
}
