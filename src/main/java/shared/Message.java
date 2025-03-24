package shared;

import java.io.Serializable;
import java.util.List;

public class Message implements Serializable {
    public MessageType type;
    public String content;
    public String senderId;
    public List<String> userList;

    public Message(MessageType type, String content, String senderId, List<String> userList) {
        this.type = type;
        this.content = content;
        this.senderId = senderId;
        this.userList = userList;
    }

    public Message(MessageType type, String content, String senderId) {
        this(type, content, senderId, null);
    }

    public Message(MessageType type, List<String> userList) {
        this(type, null, null, userList);
    }

    public Message() {}
}