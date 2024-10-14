package nl.hu.inno.hulp.messaging;

public class MessageContent {
    private String message;

    public MessageContent() {}

    public MessageContent(String message) {
        this.message = message;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    @Override
    public String toString() {
        return "MessageContent{message='" + message + "'}";
    }
}
