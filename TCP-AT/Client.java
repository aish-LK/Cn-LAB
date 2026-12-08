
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

        System.out.println("1. Arithmetic Calculator");
        System.out.println("2. Sin");
        System.out.println("3. Cos");
        System.out.println("4. Tan");
        System.out.print("Enter choice: ");

        int ch = sc.nextInt();
        out.println(ch);

        if (ch == 1) {
            System.out.print("Enter two numbers: ");
            double a = sc.nextDouble();
            double b = sc.nextDouble();

            System.out.print("Enter operator (+,-,*,/): ");
            String op = sc.next();

            out.println(a);
            out.println(b);
            out.println(op);
        }
        else {
            System.out.print("Enter angle in degrees: ");
            double a = sc.nextDouble();

            out.println(a);
            out.println(0);
        }

        System.out.println(in.readLine());

        s.close();
    }
}
