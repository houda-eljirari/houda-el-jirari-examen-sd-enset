package ma.enset.transfer.dto;

import ma.enset.transfer.model.TransferType;
import jakarta.validation.constraints.*;

public record CreateTransferRequest(

        @NotBlank
        String beneficiaryId,

        @NotBlank
        @Pattern(regexp = "\\d{24}",
                message = "Le RIB doit contenir 24 chiffres")
        String debitedAccountRib,

        @NotNull
        @DecimalMin(value = "100.01",
                message = "Le montant doit être supérieur à 100 DH")
        Double amount,

        String description,

        @NotNull
        TransferType type
) {
}