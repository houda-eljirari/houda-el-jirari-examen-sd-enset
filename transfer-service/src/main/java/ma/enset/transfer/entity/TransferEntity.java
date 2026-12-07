package ma.enset.transfer.entity;

import ma.enset.transfer.model.TransferStatus;
import ma.enset.transfer.model.TransferType;
import jakarta.persistence.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "transfers")
public class TransferEntity {

    @Id
    private String id;

    private String beneficiaryId;
    private String debitedAccountRib;
    private double amount;
    private String description;

    private LocalDateTime date;

    @Enumerated(EnumType.STRING)
    private TransferType type;

    @Enumerated(EnumType.STRING)
    private TransferStatus status;

    public TransferEntity() {
    }

    public TransferEntity(String id, String beneficiaryId,
                          String debitedAccountRib, double amount,
                          String description, LocalDateTime date,
                          TransferType type, TransferStatus status) {
        this.id = id;
        this.beneficiaryId = beneficiaryId;
        this.debitedAccountRib = debitedAccountRib;
        this.amount = amount;
        this.description = description;
        this.date = date;
        this.type = type;
        this.status = status;
    }

    public String getId() { return id; }
    public String getBeneficiaryId() { return beneficiaryId; }
    public String getDebitedAccountRib() { return debitedAccountRib; }
    public double getAmount() { return amount; }
    public String getDescription() { return description; }
    public LocalDateTime getDate() { return date; }
    public TransferType getType() { return type; }
    public TransferStatus getStatus() { return status; }

    public void setStatus(TransferStatus status) {
        this.status = status;
    }
}