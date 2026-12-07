package ma.enset.transfer.aggregate;

import ma.enset.transfer.command.*;
import ma.enset.transfer.event.*;
import ma.enset.transfer.model.TransferStatus;
import org.axonframework.commandhandling.CommandHandler;
import org.axonframework.eventsourcing.EventSourcingHandler;
import org.axonframework.modelling.command.AggregateIdentifier;
import org.axonframework.spring.stereotype.Aggregate;
import org.axonframework.modelling.command.AggregateLifecycle;

import java.util.regex.Pattern;

@Aggregate
public class TransferAggregate {

    @AggregateIdentifier
    private String id;

    private String beneficiaryId;
    private String debitedAccountRib;
    private double amount;
    private TransferStatus status;

    // Solde simulé pour le POC
    private static final double AVAILABLE_BALANCE = 10000.0;

    public TransferAggregate() {
    }

    @CommandHandler
    public TransferAggregate(CreateTransferCommand command) {

        validateTransfer(command);

        AggregateLifecycle.apply(
                new TransferCreatedEvent(
                        command.getId(),
                        command.getBeneficiaryId(),
                        command.getDebitedAccountRib(),
                        command.getAmount(),
                        command.getDescription(),
                        command.getDate(),
                        command.getType()
                )
        );
    }

    private void validateTransfer(CreateTransferCommand command) {

        if (command.getAmount() <= 100) {
            throw new IllegalArgumentException(
                    "Le montant du transfert doit être supérieur à 100 DH."
            );
        }

        if (command.getAmount() > AVAILABLE_BALANCE) {
            throw new IllegalArgumentException(
                    "Solde insuffisant pour effectuer ce transfert."
            );
        }

        if (command.getBeneficiaryId() == null ||
                command.getBeneficiaryId().isBlank()) {
            throw new IllegalArgumentException(
                    "L'identifiant du bénéficiaire est obligatoire."
            );
        }

        if (command.getDebitedAccountRib() == null ||
                !Pattern.matches("\\d{24}", command.getDebitedAccountRib())) {
            throw new IllegalArgumentException(
                    "Le RIB du compte débité doit contenir 24 chiffres."
            );
        }
    }

    @CommandHandler
    public void handle(ExecuteTransferCommand command) {

        checkPending();

        AggregateLifecycle.apply(
                new TransferExecutedEvent(command.getId())
        );
    }

    @CommandHandler
    public void handle(RejectTransferCommand command) {

        checkPending();

        AggregateLifecycle.apply(
                new TransferRejectedEvent(command.getId())
        );
    }

    @CommandHandler
    public void handle(CancelTransferCommand command) {

        checkPending();

        AggregateLifecycle.apply(
                new TransferCanceledEvent(command.getId())
        );
    }

    private void checkPending() {
        if (status != TransferStatus.PENDING) {
            throw new IllegalStateException(
                    "Seul un transfert en attente peut changer d'état."
            );
        }
    }

    @EventSourcingHandler
    public void on(TransferCreatedEvent event) {
        this.id = event.getId();
        this.beneficiaryId = event.getBeneficiaryId();
        this.debitedAccountRib = event.getDebitedAccountRib();
        this.amount = event.getAmount();
        this.status = TransferStatus.PENDING;
    }

    @EventSourcingHandler
    public void on(TransferExecutedEvent event) {
        this.status = TransferStatus.EXECUTED;
    }

    @EventSourcingHandler
    public void on(TransferRejectedEvent event) {
        this.status = TransferStatus.REJECTED;
    }

    @EventSourcingHandler
    public void on(TransferCanceledEvent event) {
        this.status = TransferStatus.CANCELED;
    }
}