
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
        double a = Double.parseDouble(in.readLine());
        double b = Double.parseDouble(in.readLine());
        double result = 0;

        if (choice.equals("1")) {
            switch (in.readLine()) {
                case "+": result = a + b; break;
                case "-": result = a - b; break;
                case "*": result = a * b; break;
                case "/": result = a / b; break;
            }
        }
        else {
            switch (choice) {
                case "2": result = Math.sin(Math.toRadians(a)); break;
                case "3": result = Math.cos(Math.toRadians(a)); break;
                case "4": result = Math.tan(Math.toRadians(a)); break;
            }
        }

        out.println("Result = " + result);
        s.close();
        ss.close();
    }
}
