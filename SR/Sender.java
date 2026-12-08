
import java.net.*;

class Sender {
    public static void main(String[] args) throws Exception {
        DatagramSocket ds = new DatagramSocket();
        ds.setSoTimeout(2000);
        InetAddress ip = InetAddress.getByName("127.0.0.1");

        boolean[] acked = new boolean[5];

        // Send all frames
        for (int i = 0; i < 5; i++) {
            byte[] b = {(byte) i};
            ds.send(new DatagramPacket(b, 1, ip, 5000));
            System.out.println("Sent frame: " + i);
        }

        // Receive ACKs and resend only missing frames
        while (true) {
            try {
                byte[] a = new byte[1];
                DatagramPacket p = new DatagramPacket(a, 1);
                ds.receive(p);

                int n = a[0];
                if (n >= 0 && n < 5) {
                    acked[n] = true;
                    System.out.println("ACK received: " + n);
                }

                boolean done = true;
                for (boolean x : acked)
                    if (!x) done = false;

                if (done) break;

            } catch (SocketTimeoutException e) {
                for (int i = 0; i < 5; i++) {
                    if (!acked[i]) {
                        byte[] b = {(byte) i};
                        ds.send(new DatagramPacket(b, 1, ip, 5000));
                        System.out.println("Resending only frame: " + i);
                    }
                }
            }
        }

        System.out.println("Transmission Complete!");
        ds.close();
    }
}
