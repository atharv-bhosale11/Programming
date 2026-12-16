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

}
