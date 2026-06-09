package lk.ijse;

import javafx.scene.control.TextField;

import java.io.IOException;
import java.lang.reflect.Array;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.ArrayList;
import java.util.Arrays;


public class Server {

    public static void main(String[] args) {
        try {


            ServerSocket serverSocket = new ServerSocket(6000);

            System.out.println("[Auction Server Started - Port 6000]");
            System.out.println("[Item: Vintage Watch | Starting Price : LKR, 5000]");

            while (true) {

                Socket socket = serverSocket.accept();

                ClientHandler clientHandler = new ClientHandler(socket);

                new Thread(clientHandler).start();

                System.out.println("Client Connected : " + Client.clientName);

            }


        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
