package ma.enset.transfer.event;

import ma.enset.transfer.model.TransferType;

import java.time.LocalDateTime;

public class TransferCreatedEvent {

    private final String id;
    private final String beneficiaryId;
    private final String debitedAccountRib;
    private final double amount;
    private final String description;
    private final LocalDateTime date;
    private final TransferType type;

    public TransferCreatedEvent(String id, String beneficiaryId,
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