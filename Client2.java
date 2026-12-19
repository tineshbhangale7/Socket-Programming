import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.net.Socket;
import java.util.Scanner;

public class Client2 {
    static void main() {
        try
        {
            Socket s = new Socket("localhost",6666);
            DataOutputStream dos = new DataOutputStream(s.getOutputStream());
            DataInputStream dis = new DataInputStream(s.getInputStream());

            Thread t1 = new Thread(
                    ()->
                    {
                        while(true)
                        {
                            Scanner sc = new Scanner(System.in);
                            System.out.print("Client : ");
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
                                System.out.println("Server : " + str);
                                System.out.print("Client : ");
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