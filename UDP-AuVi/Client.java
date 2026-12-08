
import java.net.*;
import java.io.*;
import java.util.*;

class Client {
    public static void main(String[] args) throws Exception {
        DatagramSocket ds = new DatagramSocket();
        ds.setSoTimeout(1000);

        Scanner sc = new Scanner(System.in);

        System.out.println("1. Audio File Transfer");
        System.out.println("2. Video File Transfer");
        System.out.print("Enter choice: ");
        int ch = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter file name: ");
        String name = sc.nextLine();

        File file = new File(name);
        if (!file.exists()) {
            System.out.println("File not found!");
            ds.close();
            return;
        }

        InetAddress ip = InetAddress.getByName("127.0.0.1");
        int port = 5000;

        ByteArrayOutputStream mb = new ByteArrayOutputStream();
        DataOutputStream md = new DataOutputStream(mb);
        md.writeUTF(file.getName());
        md.writeLong(file.length());

        byte[] meta = mb.toByteArray();
        ds.send(new DatagramPacket(meta, meta.length, ip, port));

        FileInputStream fis = new FileInputStream(file);
        byte[] buffer = new byte[1000];
        int n, seq = 0;

        while ((n = fis.read(buffer)) != -1) {
            ByteArrayOutputStream out = new ByteArrayOutputStream();
            DataOutputStream dout = new DataOutputStream(out);
            dout.writeInt(seq);
            dout.write(buffer, 0, n);

            byte[] data = out.toByteArray();
            DatagramPacket packet =
                new DatagramPacket(data, data.length, ip, port);

            boolean sent = false;
            while (!sent) {
                ds.send(packet);
                try {
                    byte[] ab = new byte[4];
                    DatagramPacket ap = new DatagramPacket(ab, ab.length);
                    ds.receive(ap);

                    DataInputStream ad = new DataInputStream(
                        new ByteArrayInputStream(ab, 0, ap.getLength()));

                    if (ad.readInt() == seq)
                        sent = true;
                } catch (SocketTimeoutException e) {
                    System.out.println("Retrying packet " + seq);
                }
            }
            seq++;
        }

        fis.close();
        System.out.println("File sent successfully!");
        ds.close();
    }
}
