package ma.enset.beneficiary.controller;

import jakarta.validation.Valid;
import ma.enset.beneficiary.command.CreateBeneficiaryCommand;
import ma.enset.beneficiary.dto.CreateBeneficiaryRequest;
import org.axonframework.commandhandling.gateway.CommandGateway;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;
import java.util.UUID;
import ma.enset.beneficiary.entity.BeneficiaryEntity;
import ma.enset.beneficiary.repository.BeneficiaryRepository;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/beneficiaries")
public class BeneficiaryController {

    private final CommandGateway commandGateway;
    private final BeneficiaryRepository repository;

    public BeneficiaryController(
            CommandGateway commandGateway,
            BeneficiaryRepository repository) {
        this.commandGateway = commandGateway;
        this.repository = repository;
    }

    @GetMapping
    public List<BeneficiaryEntity> getAllBeneficiaries() {
        return repository.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getBeneficiaryById(
            @PathVariable String id) {

        Optional<BeneficiaryEntity> beneficiary =
                repository.findById(id);

        if (beneficiary.isEmpty()) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(beneficiary.get());
    }

    @PostMapping
    public ResponseEntity<?> createBeneficiary(
            @Valid @RequestBody CreateBeneficiaryRequest request) {

        String id = UUID.randomUUID().toString();

        try {
            commandGateway.sendAndWait(
                    new CreateBeneficiaryCommand(
                            id,
                            request.name(),
                            request.firstName(),
                            request.rib(),
                            request.personType().name()
                    )
            );

            return ResponseEntity
                    .status(HttpStatus.CREATED)
                    .body(Map.of(
                            "message", "Beneficiary created successfully",
                            "id", id
                    ));

        } catch (Exception exception) {
            return ResponseEntity
                    .badRequest()
                    .body(Map.of(
                            "error", exception.getMessage()
                    ));
        }
    }
}
