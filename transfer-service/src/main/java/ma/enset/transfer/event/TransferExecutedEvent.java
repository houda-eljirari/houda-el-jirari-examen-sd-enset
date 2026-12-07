package ma.enset.transfer.event;

public class TransferExecutedEvent {

    private final String id;

    public TransferExecutedEvent(String id) {
        this.id = id;
    }

    public String getId() {
        return id;
    }
}