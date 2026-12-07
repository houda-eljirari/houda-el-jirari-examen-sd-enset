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

@RestController
@RequestMapping("/api/beneficiaries")
public class BeneficiaryController {

    private final CommandGateway commandGateway;

    public BeneficiaryController(CommandGateway commandGateway) {
        this.commandGateway = commandGateway;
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
