package server;

import shared.Message;
import shared.MessageType;

import java.io.IOException;
import java.io.ObjectOutputStream;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.ArrayList;
import java.util.logging.Level;
import java.util.logging.Logger;

public class Server extends Thread {

    ServerSocket server;
    ArrayList<SClient> clients;
    int clientCounter = 1;

    public Server(int port) throws IOException {
        this.server = new ServerSocket(port);
        this.clients = new ArrayList<>();
    }

    public void Start() {
        this.start();
    }

    public void SentMsgAll(Message msg) throws IOException {
        for (SClient client : clients) {
            client.SendMsg(msg);
        }
    }

    public ArrayList<String> getClientIDs() {
        ArrayList<String> ids = new ArrayList<>();
        for (SClient c : clients) {
            ids.add(c.clientId);
        }
        return ids;
    }

    @Override
    public void run() {
        try {
            while (!this.server.isClosed()) {
                Socket acceptedSocket = this.server.accept();
                System.out.println("Yeni bağlantı alındı: " + acceptedSocket.getInetAddress());

                String clientId = "client-" + clientCounter++;
                SClient nclient = new SClient(acceptedSocket, this, clientId);
                this.clients.add(nclient);
                nclient.Listen();


                Message assignIdMsg = new Message(MessageType.ASSIGN_ID, null, clientId);
                nclient.SendMsg(assignIdMsg);


                Message userListMsg = new Message(MessageType.USER_LIST, getClientIDs());
                nclient.SendMsg(userListMsg);


                Message joinedMsg = new Message(MessageType.NEW_USER_JOINED, null, clientId);
                for (SClient client : clients) {
                    if (!client.clientId.equals(clientId)) {
                        client.SendMsg(joinedMsg);
                    }
                }
            }
        } catch (IOException ex) {
            Logger.getLogger(Server.class.getName()).log(Level.SEVERE, null, ex);
        }
    }
}