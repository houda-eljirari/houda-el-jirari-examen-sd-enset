package ma.enset.transfer.command;

import org.axonframework.modelling.command.TargetAggregateIdentifier;

public class CancelTransferCommand {

    @TargetAggregateIdentifier
    private final String id;

    public CancelTransferCommand(String id) {
        this.id = id;
    }

    public String getId() {
        return id;
    }
}