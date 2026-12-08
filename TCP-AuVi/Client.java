
import java.net.*;
import java.io.*;
import java.util.*;

class Client {
    public static void main(String[] args) throws Exception {
        Socket s = new Socket("127.0.0.1", 5000);

        Scanner sc = new Scanner(System.in);
        System.out.println("1. Audio Transfer");
        System.out.println("2. Video Transfer");
        System.out.print("Enter choice: ");

        int ch = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter file name: ");
        String filename = sc.nextLine();

        DataOutputStream dos = new DataOutputStream(s.getOutputStream());
        FileInputStream fis = new FileInputStream(filename);

        dos.writeUTF(filename);

        byte[] b = new byte[4096];
        int n;

        while ((n = fis.read(b)) != -1)
            dos.write(b, 0, n);

        s.shutdownOutput();

        System.out.println("File sent successfully!");

        fis.close();
        s.close();
    }
}
