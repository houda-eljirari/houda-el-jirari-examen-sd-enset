package ma.enset.transfer.event;

public class TransferCanceledEvent {

    private final String id;

    public TransferCanceledEvent(String id) {
        this.id = id;
    }

    public String getId() {
        return id;
    }
}