package ma.enset.transfer.event;

public class TransferRejectedEvent {

    private final String id;

    public TransferRejectedEvent(String id) {
        this.id = id;
    }

    public String getId() {
        return id;
    }
}