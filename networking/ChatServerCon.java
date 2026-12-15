import java.net.*;
import java.io.*;

public class ChatServerCon {
    public static void main(String[] args) throws Exception {
		//Creates a server socket. Listens on port 5000
        ServerSocket server = new ServerSocket(5000);
        System.out.println("Server started... waiting for client");
		//Waits for a client to connect. program stops here until client connects
        Socket socket = server.accept();
        System.out.println("Client connected!");
		//socket.getInputStream() receive raw byte stream from client
		//then InputStreamReader convert byte steam into chars
		//BufferedReader allows reading full lines using function readLine()
        BufferedReader in = new BufferedReader(
                new InputStreamReader(socket.getInputStream()));

        String msg;

        while (true) {
            msg = in.readLine();//Blocks until a message arrives

            if (msg == null) break; // client disconnected

            System.out.println("Client: " + msg);

            if (msg.equalsIgnoreCase("exit")) {
                System.out.println("Client closed chat.");
                break;
            }
        }

        socket.close();
        server.close(); //Stops server completely (frees port 5000)
    }
}
