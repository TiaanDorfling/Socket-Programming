import java.net.*;
import java.io.*;

public class FacebookServer {
    private ServerSocket server = null;
    private Socket socket = null;
    private DataInputStream in = null;

    public FacebookServer(int port){
        try{

            server = new ServerSocket(port);
            System.out.println("Facebook server started, waiting for client to connect...");

            socket = server.accept();
            System.out.println("Client connected.");

            in = new DataInputStream(new BufferedInputStream(socket.getInputStream()));
            String line = "";

            while (!line.equals("Over")){
                line = in.readUTF();
                if (!line.equals("Over")){
                    System.out.println("Wall Post received: "+line);
                }
            }

            System.out.println("Connection closed");
            socket.close();
            in.close();

        } catch(IOException i){
            System.out.println(i);
        }
    }
    public static void main(String[] args){
        new FacebookServer(5000);
    }
}
