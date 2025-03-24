package client;

import shared.Message;
import shared.MessageType;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.net.Socket;
import java.util.List;

public class CClient extends Thread {

    Socket csocket;
    ObjectOutputStream output;
    ObjectInputStream input;
    String myId;

    public void Connect(String ip, int port) throws IOException {
        this.csocket = new Socket(ip, port);
        this.output = new ObjectOutputStream(this.csocket.getOutputStream());
        this.input = new ObjectInputStream(this.csocket.getInputStream());
    }

    public void SendMsg(String msg) throws IOException {
        Message m = new Message(MessageType.MESSAGE, msg, myId);
        this.output.writeObject(m);
        this.output.flush();
    }

    public void Listen() throws IOException {
        this.start();
    }

    @Override
    public void run() {
        while (this.csocket.isConnected()) {
            try {
                Message m = (Message) this.input.readObject();
                switch (m.type) {
                    case ASSIGN_ID:
                        this.myId = m.senderId;
                        AppMain.lst_msgs_model.addElement("Your ID: " + myId);
                        break;
                    case USER_LIST:
                        AppMain.lst_users_model.clear();
                        for (String userId : m.userList) {
                            AppMain.lst_users_model.addElement(userId);
                        }
                        break;
                    case NEW_USER_JOINED:
                        AppMain.lst_users_model.addElement(m.senderId);
                        AppMain.lst_msgs_model.addElement("New user joined: " + m.senderId);
                        break;
                    case MESSAGE:
                        AppMain.lst_msgs_model.addElement(m.senderId + ": " + m.content);
                        break;
                }
            } catch (IOException | ClassNotFoundException ex) {
                break;
            }
        }
    }
}