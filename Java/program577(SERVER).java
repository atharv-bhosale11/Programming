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

    public static void handleClient(Socket socket)
    {
        try
        {
            DataInputStream input =
                new DataInputStream(socket.getInputStream());

            String fileName = input.readUTF();

            File file = new File("received_" + new File(fileName).getName());

            try(FileOutputStream output = new FileOutputStream(file))
            {
                byte[] buffer = new byte[4096];

                int bytesRead;

                while((bytesRead = input.read(buffer)) != -1)
                {
                    output.write(buffer, 0, bytesRead);
                }
            }

            System.out.println("File Received: " + file.getName());

            socket.close();
        }
        catch(IOException e)
        {
            System.out.println("Transfer Error: " + e.getMessage());
        }
    }
}

