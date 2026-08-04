import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.Arrays;

public class Main {
    public static void main() {

        try(ServerSocket serverSocket = new ServerSocket(7379)) {

            while(true) {

                Socket incomingReq = serverSocket.accept();
                System.out.println("Incoming request from: " + incomingReq.getRemoteSocketAddress());

                InputStream in = incomingReq.getInputStream();
                OutputStream out = incomingReq.getOutputStream();

                while(true) {
                    byte buffer[] = new byte[1024];
                    int bytesRead = in.read(buffer);
                    if(bytesRead == -1) {
                        System.out.println("Disconnected client "+ incomingReq.getRemoteSocketAddress());
                        break;
                    }

                    System.out.println("Recieved bytes:");
                    for(byte it : buffer)
                            System.out.print((char)it);

                    out.write(buffer, 0, bytesRead);
//                    out.flush();
                }
                incomingReq.close();
            }

        } catch (IOException e) {
            System.out.println("Couldn't start server: IOException "+e.getMessage());
        }
    }
}