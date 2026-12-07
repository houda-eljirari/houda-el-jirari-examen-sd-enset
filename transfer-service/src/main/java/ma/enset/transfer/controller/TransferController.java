package ma.enset.transfer.controller;

import ma.enset.transfer.command.*;
import ma.enset.transfer.dto.CreateTransferRequest;
import ma.enset.transfer.entity.TransferEntity;
import ma.enset.transfer.model.TransferStatus;
import ma.enset.transfer.repository.TransferRepository;

import jakarta.validation.Valid;

import org.axonframework.commandhandling.gateway.CommandGateway;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;
import java.util.UUID;

@RestController
@RequestMapping("/api/transfers")
public class TransferController {

    private final CommandGateway commandGateway;
    private final TransferRepository repository;

    public TransferController(CommandGateway commandGateway,
                              TransferRepository repository) {
        this.commandGateway = commandGateway;
        this.repository = repository;
    }

    @PostMapping
    public ResponseEntity<?> createTransfer(
            @Valid @RequestBody CreateTransferRequest request) {

        String id = UUID.randomUUID().toString();

        try {
            commandGateway.sendAndWait(
                    new CreateTransferCommand(
                            id,
                            request.beneficiaryId(),
                            request.debitedAccountRib(),
                            request.amount(),
                            request.description(),
                            LocalDateTime.now(),
                            request.type()
                    )
            );

            return ResponseEntity.status(HttpStatus.CREATED).body(
                    Map.of(
                            "message", "Transfert créé avec succès",
                            "id", id,
                            "status", TransferStatus.PENDING
                    )
            );

        } catch (Exception e) {
            return ResponseEntity.badRequest().body(
                    Map.of("error", e.getMessage())
            );
        }
    }

    @GetMapping
    public List<TransferEntity> getAllTransfers() {
        return repository.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<TransferEntity> getTransferById(
            @PathVariable String id) {

        return repository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PutMapping("/{id}/execute")
    public ResponseEntity<?> executeTransfer(@PathVariable String id) {
        return changeStatus(id, new ExecuteTransferCommand(id));
    }

    @PutMapping("/{id}/reject")
    public ResponseEntity<?> rejectTransfer(@PathVariable String id) {
        return changeStatus(id, new RejectTransferCommand(id));
    }

    @PutMapping("/{id}/cancel")
    public ResponseEntity<?> cancelTransfer(@PathVariable String id) {
        return changeStatus(id, new CancelTransferCommand(id));
    }

    private ResponseEntity<?> changeStatus(String id, Object command) {
        try {
            if (!repository.existsById(id)) {
                return ResponseEntity.notFound().build();
            }

            commandGateway.sendAndWait(command);

            return ResponseEntity.ok(
                    Map.of("message", "État du transfert modifié avec succès")
            );

        } catch (Exception e) {
            return ResponseEntity.badRequest().body(
                    Map.of("error", e.getMessage())
            );
        }
    }
}