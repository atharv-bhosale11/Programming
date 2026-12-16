import java.io.*;
import java.net.*;

public class FileClient
{
    public static void main(String[] args) 
    {
        String serverAddress = "localhost";
        int port = 5000;

        String filePath = "sample.txt";

        File file = new File(filePath);

        if(!file.isFile())
        {
            System.out.println("File not found!");
            return;
        }

         try(Socket socket = new Socket(serverAddress, port))
        {
            DataOutputStream output =
                new DataOutputStream(socket.getOutputStream());

            FileInputStream input =
                new FileInputStream(file);

            output.writeUTF(file.getName());

            byte[] buffer = new byte[4096];

            int bytesRead;

            while((bytesRead = input.read(buffer)) != -1)
            {
                output.write(buffer, 0, bytesRead);
            }

            output.flush();

            input.close();

            socket.shutdownOutput();

            System.out.println("File Sent Successfully!");

        }
        catch(IOException e)
        {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
