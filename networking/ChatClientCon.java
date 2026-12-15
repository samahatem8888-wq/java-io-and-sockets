import java.net.*;
import java.io.*;
import java.util.Scanner;

public class ChatClientCon {
    public static void main(String[] args) throws Exception {
		//Connects to server running on: IP 'localhost' (your own PC) and Port '5000'
        Socket socket = new Socket("localhost", 5000);
		//socket.getOutputStream() gets output stream from OS to send data to server
		//PrintWriter allows sending text easily and true "sends immediately"
        PrintWriter out = new PrintWriter(socket.getOutputStream(), true);
        Scanner sc = new Scanner(System.in);//Reads user input from keyboard
        String msg;
        System.out.println("Type messages (type 'exit' to close):");
        while (true) {
            msg = sc.nextLine(); //Reads one line from keyboard when press enter
            out.println(msg); //Sends message to server
            if (msg.equalsIgnoreCase("exit")) {
                break;
            }
        }

        socket.close();
        sc.close();
    }
}
