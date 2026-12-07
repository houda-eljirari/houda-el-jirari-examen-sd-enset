package ma.enset.transfer.command;

import ma.enset.transfer.model.TransferType;
import org.axonframework.modelling.command.TargetAggregateIdentifier;

import java.time.LocalDateTime;

public class CreateTransferCommand {

    @TargetAggregateIdentifier
    private final String id;

    private final String beneficiaryId;
    private final String debitedAccountRib;
    private final double amount;
    private final String description;
    private final LocalDateTime date;
    private final TransferType type;

    public CreateTransferCommand(String id, String beneficiaryId,
                                 String debitedAccountRib, double amount,
                                 String description, LocalDateTime date,
                                 TransferType type) {
        this.id = id;
        this.beneficiaryId = beneficiaryId;
        this.debitedAccountRib = debitedAccountRib;
        this.amount = amount;
        this.description = description;
        this.date = date;
        this.type = type;
    }

    public String getId() { return id; }
    public String getBeneficiaryId() { return beneficiaryId; }
    public String getDebitedAccountRib() { return debitedAccountRib; }
    public double getAmount() { return amount; }
    public String getDescription() { return description; }
    public LocalDateTime getDate() { return date; }
    public TransferType getType() { return type; }
}