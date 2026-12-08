
import java.net.*;
import java.io.*;
import java.util.*;

class Client {
    public static void main(String[] args) throws Exception {
        Socket s = new Socket("127.0.0.1", 5000);

        BufferedReader in = new BufferedReader(
            new InputStreamReader(s.getInputStream()));
        PrintWriter out = new PrintWriter(s.getOutputStream(), true);

        Scanner sc = new Scanner(System.in);

        System.out.println("1. Say Hello");
        System.out.println("2. File Transfer");
        System.out.print("Enter choice: ");
        int ch = sc.nextInt();
        sc.nextLine();

        out.println(ch);

        if (ch == 1) {
            System.out.println("Server: " + in.readLine());
            out.println("Hello Server!");
        }
        else if (ch == 2) {
            FileInputStream fis = new FileInputStream("sample.txt");
            OutputStream os = s.getOutputStream();

            byte[] b = new byte[1024];
            int n;
            while ((n = fis.read(b)) != -1)
                os.write(b, 0, n);

            s.shutdownOutput();
            fis.close();
            System.out.println("File sent successfully!");
        }

        s.close();
    }
}
