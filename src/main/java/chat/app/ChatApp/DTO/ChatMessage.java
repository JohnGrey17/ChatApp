package chat.app.ChatApp.DTO;

public class ChatMessage {

    private String chatId;
    private String responsible;
    private String text;
    private String sender;

    public ChatMessage() {
    }

    public ChatMessage(String chatId, String responsible, String text, String sender) {
        this.chatId = chatId;
        this.responsible = responsible;
        this.text = text;
        this.sender = sender;
    }

    public String getChatId() {
        return chatId;
    }

    public void setChatId(String chatId) {
        this.chatId = chatId;
    }

    public String getResponsible() {
        return responsible;
    }

    public void setResponsible(String responsible) {
        this.responsible = responsible;
    }

    public String getText() {
        return text;
    }

    public void setText(String text) {
        this.text = text;
    }

    public String getSender() {
        return sender;
    }

    public void setSender(String sender) {
        this.sender = sender;
    }
}