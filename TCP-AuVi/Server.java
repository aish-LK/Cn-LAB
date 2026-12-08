
import java.net.*;
import java.io.*;

class Server {
    public static void main(String[] args) throws Exception {
        ServerSocket ss = new ServerSocket(5000);
        System.out.println("Server waiting...");

        Socket s = ss.accept();

        DataInputStream dis = new DataInputStream(s.getInputStream());

        String filename = dis.readUTF();
        FileOutputStream fos = new FileOutputStream("received_" + filename);

        byte[] b = new byte[4096];
        int n;

        while ((n = dis.read(b)) != -1)
            fos.write(b, 0, n);

        System.out.println("File received: " + filename);

        fos.close();
        s.close();
        ss.close();
    }
}
