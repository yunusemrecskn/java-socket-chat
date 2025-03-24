package server;

import shared.Message;
import shared.MessageType;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.net.Socket;

public class SClient extends Thread {

    Socket csocket;
    ObjectOutputStream output;
    ObjectInputStream input;
    Server server;
    String clientId;

    public SClient(Socket acceptedSocket, Server server, String clientId) throws IOException {
        this.csocket = acceptedSocket;
        this.server = server;
        this.clientId = clientId;
        this.output = new ObjectOutputStream(csocket.getOutputStream());
        this.input = new ObjectInputStream(csocket.getInputStream());
    }

    public void Listen() throws IOException {
        this.start();
    }

    public void SendMsg(Message msg) throws IOException {
        this.output.writeObject(msg);
        this.output.flush();
    }

    @Override
    public void run() {
        try {
            while (this.csocket.isConnected()) {
                Message msg = (Message) this.input.readObject();
                System.out.println(clientId + " -> " + msg.content);


                if (msg.type == MessageType.MESSAGE) {
                    server.SentMsgAll(new Message(MessageType.MESSAGE, msg.content, clientId));
                }
            }
        } catch (Exception ex) {
            System.out.println("Client disconnected: " + clientId);
            server.clients.remove(this);
        }
    }
}