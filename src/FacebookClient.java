import java.net.*;
import java.io.*;

public class FacebookClient {
    private Socket socket = null;
    private DataOutputStream out = null;

    public FacebookClient(String address, int port){
        try{
            socket = new Socket(address, port);
            System.out.println("Connected to Facebook Server.");

            out = new DataOutputStream(socket.getOutputStream());

            // Simulate wall post
            String wallPost = "User123: Just had the best coffee ever! #blessed";
            out.writeUTF(wallPost);
            System.out.println("Wall post sent.");

            //send end-of-message signal
            out.writeUTF("Over");

            out.close();
            socket.close();

        } catch (IOException i){
            System.out.println(i);
        }
    }

    public static void main(String[] args){
        new FacebookClient("127.0.0.1",5000);
    }
}
