import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.Scanner;

public class Server2 {
    static void main() {
        try
        {
            System.out.println("Server is starting....");
            ServerSocket ss = new ServerSocket(6666);
            Socket s = ss.accept();
            DataOutputStream dos = new DataOutputStream(s.getOutputStream());
            DataInputStream dis = new DataInputStream(s.getInputStream());
            Thread t1 = new Thread(
                    ()->
                    {
                        while(true)
                        {
                            Scanner sc = new Scanner(System.in);

                            System.out.print("Server : ");
                            String str = sc.nextLine();
                            try{
                                dos.writeUTF(str);
                                dos.flush();
                            }
                            catch (Exception e)
                            {
                                System.out.println(e.getMessage());
                            }
                        }
                    }
            );
            Thread t2 = new Thread(
                    ()->
                    {
                        while(true)
                        {
                            try{
                                String str = dis.readUTF();
                                System.out.println();
                                System.out.println("Client : " + str);
                                System.out.print("Server : ");
                            }
                            catch (Exception e)
                            {
                                System.out.println(e.getMessage());
                            }
                        }
                    }
            );
            t1.start();
            t2.start();
        }
        catch (Exception e)
        {
            System.out.println(e.getMessage());
        }
    }
}