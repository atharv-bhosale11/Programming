import java.io.*;
import java.net.*;

public class FileServer
{
    public static void main(String[] args)
    {
        int port = 5000;

        try(ServerSocket server = new ServerSocket(port))
        {
            System.out.println("File Server Started...");
            System.out.println("Waiting for clients...");

            while(true)
            {
                Socket client = server.accept();

                System.out.println("Client Connected: "
                                   + client.getInetAddress());

                Thread thread = new Thread(() ->
                {
                    handleClient(client);
                });

                thread.start();
            }
        }
        catch(IOException e)
        {
            System.out.println(e.getMessage());
        }
    }

    
