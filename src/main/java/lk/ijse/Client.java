package lk.ijse;

import javafx.application.Application;
import javafx.application.Platform;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.Scanner;

//
//For Supervisor - Please, When you Run this "Client.java" file,
//please remember to set configuration as "Allow multiple instance" for prohibit.
//

public class Client extends Application {
    private Socket socket;
    private DataInputStream dis;
    private DataOutputStream dos;

    public static String clientName;

    @FXML
    private TextArea txtArea;

    @FXML
    private TextField txtMessage;

    @FXML
    private Label clientNameLabel;

    @FXML
    private static Label infoLabel;

    public void initialize() {

        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter your name: ");
        clientName = scanner.nextLine();

        new Thread(() -> {
            try {
                socket = new Socket("localhost", 6000);
                dis = new DataInputStream(socket.getInputStream());
                dos = new DataOutputStream(socket.getOutputStream());

                clientNameLabel.setText(clientName);



                while (true) {
                    String message = dis.readUTF();

                    Platform.runLater(() -> txtArea.appendText(message + "\n"));
                }

            } catch (IOException e) {
                e.printStackTrace();
            }
        }).start();


    }

    @FXML
    void sendOnAction(ActionEvent event) {
        try {
            String message = clientName + " : " + txtMessage.getText();

            dos.writeUTF(message);
            dos.flush();

            txtMessage.clear();



        } catch (IOException e) {
            e.printStackTrace();
        }
    }


    public static void main(String[] args) {
        launch(args);
    }

    @Override
    public void start(Stage stage) throws Exception {
        Scene scene = new Scene(FXMLLoader.load(getClass().getResource("/client.fxml")));
        stage.setScene(scene);
        stage.setTitle("Client");
        stage.show();
    }

    @FXML
    public void stop() {
        try {
            socket.close();

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
