package ma.enset.beneficiary.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import ma.enset.beneficiary.model.PersonType;

public record CreateBeneficiaryRequest(

        @NotBlank
        String name,

        @NotBlank
        String firstName,

        @NotBlank
        String rib,

        @NotNull
        PersonType personType

) {
}
