public class NetworkMessage {

    private MessageType type;
    private int playerID;
    private String data;

    public NetworkMessage(MessageType type, int playerID, String data) {
        this.type = type;
        this.playerID = playerID;
        this.data = data;
    }

    public MessageType getType() {
        return type;
    }

    public void setType(MessageType type) {
        this.type = type;
    }

    public int getPlayerID() {
        return playerID;
    }

    public void setPlayerID(int playerID) {
        this.playerID = playerID;
    }

    public String getData() {
        return data;
    }

    public void setData(String data) {
        this.data = data;
    }

    public MessageType getType(){

    }

    enum MessageType{

    }
}
