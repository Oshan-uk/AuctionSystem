package lk.ijse;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.net.Socket;
import java.util.ArrayList;

public class ClientHandler implements Runnable {

    public static ArrayList<ClientHandler> clients = new ArrayList<>();

    private Socket socket;
    private DataInputStream dis;
    private DataOutputStream dos;

    public ClientHandler(Socket socket) {

        try {

            this.socket = socket;

            dis = new DataInputStream(
                    socket.getInputStream()
            );

            dos = new DataOutputStream(
                    socket.getOutputStream()
            );

            clients.add(this);

        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @Override
    public void run() {

        while (true) {

            try {

                String message = dis.readUTF();

                broadcast(message);

            } catch (IOException e) {

                clients.remove(this);

                System.out.println("Client Disconnected");

                break;
            }
        }
    }

    public void broadcast(String message) {

        for (ClientHandler client : clients) {

            try {

                client.dos.writeUTF(message);
                client.dos.flush();

            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }
}

