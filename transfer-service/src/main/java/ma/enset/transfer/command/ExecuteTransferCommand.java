package ma.enset.transfer.command;

import org.axonframework.modelling.command.TargetAggregateIdentifier;

public class ExecuteTransferCommand {

    @TargetAggregateIdentifier
    private final String id;

    public ExecuteTransferCommand(String id) {
        this.id = id;
    }

    public String getId() {
        return id;
    }
}