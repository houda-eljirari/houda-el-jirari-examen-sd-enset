package ma.enset.transfer.handler;

import ma.enset.transfer.entity.TransferEntity;
import ma.enset.transfer.event.*;
import ma.enset.transfer.model.TransferStatus;
import ma.enset.transfer.repository.TransferRepository;

import org.axonframework.eventhandling.EventHandler;
import org.springframework.stereotype.Component;

@Component
public class TransferProjectionHandler {

    private final TransferRepository repository;

    public TransferProjectionHandler(TransferRepository repository) {
        this.repository = repository;
    }

    @EventHandler
    public void on(TransferCreatedEvent event) {

        TransferEntity entity = new TransferEntity(
                event.getId(),
                event.getBeneficiaryId(),
                event.getDebitedAccountRib(),
                event.getAmount(),
                event.getDescription(),
                event.getDate(),
                event.getType(),
                TransferStatus.PENDING
        );

        repository.save(entity);
    }

    @EventHandler
    public void on(TransferExecutedEvent event) {
        updateStatus(event.getId(), TransferStatus.EXECUTED);
    }

    @EventHandler
    public void on(TransferRejectedEvent event) {
        updateStatus(event.getId(), TransferStatus.REJECTED);
    }

    @EventHandler
    public void on(TransferCanceledEvent event) {
        updateStatus(event.getId(), TransferStatus.CANCELED);
    }

    private void updateStatus(String id, TransferStatus status) {
        repository.findById(id).ifPresent(entity -> {
            entity.setStatus(status);
            repository.save(entity);
        });
    }
}