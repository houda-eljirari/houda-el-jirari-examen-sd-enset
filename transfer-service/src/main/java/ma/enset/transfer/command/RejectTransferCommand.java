package ma.enset.transfer.command;

import org.axonframework.modelling.command.TargetAggregateIdentifier;

public class RejectTransferCommand {

    @TargetAggregateIdentifier
    private final String id;

    public RejectTransferCommand(String id) {
        this.id = id;
    }

    public String getId() {
        return id;
    }
}