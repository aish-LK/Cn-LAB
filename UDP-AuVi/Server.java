
import java.net.*;
import java.io.*;

class Server {
    public static void main(String[] args) throws Exception {
        DatagramSocket ds = new DatagramSocket(5000);
        System.out.println("Waiting for audio/video file...");

        byte[] meta = new byte[1024];
        DatagramPacket mp = new DatagramPacket(meta, meta.length);
        ds.receive(mp);

        DataInputStream in = new DataInputStream(
            new ByteArrayInputStream(meta, 0, mp.getLength()));

        String filename = in.readUTF();
        long size = in.readLong();

        FileOutputStream fos =
            new FileOutputStream("received_" + filename);

        int expected = 0;
        long received = 0;

        while (received < size) {
            byte[] buffer = new byte[1100];
            DatagramPacket p = new DatagramPacket(buffer, buffer.length);
            ds.receive(p);

            DataInputStream din = new DataInputStream(
                new ByteArrayInputStream(buffer, 0, p.getLength()));

            int seq = din.readInt();
            int len = p.getLength() - 4;

            if (seq == expected) {
                fos.write(buffer, 4, len);
                received += len;
                expected++;
            }

            ByteArrayOutputStream out = new ByteArrayOutputStream();
            DataOutputStream dout = new DataOutputStream(out);
            dout.writeInt(seq);

            byte[] ack = out.toByteArray();
            ds.send(new DatagramPacket(
                ack, ack.length, p.getAddress(), p.getPort()));
        }

        fos.close();
        System.out.println("File received: received_" + filename);
        ds.close();
    }
}
