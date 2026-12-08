
import java.net.*;
import java.io.*;

class Server {
    public static void main(String[] args) throws Exception {
        ServerSocket ss = new ServerSocket(5000);
        System.out.println("Server waiting...");
        Socket s = ss.accept();

        BufferedReader in = new BufferedReader(
            new InputStreamReader(s.getInputStream()));
        PrintWriter out = new PrintWriter(s.getOutputStream(), true);

        String choice = in.readLine();

        if (choice.equals("1")) {
            out.println("Hello Client!");
            System.out.println("Client: " + in.readLine());
        }
        else if (choice.equals("2")) {
            FileOutputStream fos = new FileOutputStream("received.txt");
            InputStream is = s.getInputStream();

            byte[] b = new byte[1024];
            int n;
            while ((n = is.read(b)) != -1)
                fos.write(b, 0, n);

            fos.close();
            System.out.println("File received successfully!");
        }

        s.close();
        ss.close();
    }
}
