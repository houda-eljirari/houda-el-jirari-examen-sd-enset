package ma.enset.beneficiary.command;

import org.axonframework.modelling.command.TargetAggregateIdentifier;

public class CreateBeneficiaryCommand {

    @TargetAggregateIdentifier
    private final String id;

    private final String name;
    private final String firstName;
    private final String rib;
    private final String personType;

    public CreateBeneficiaryCommand(
            String id,
            String name,
            String firstName,
            String rib,
            String personType) {
        this.id = id;
        this.name = name;
        this.firstName = firstName;
        this.rib = rib;
        this.personType = personType;
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getFirstName() {
        return firstName;
    }

    public String getRib() {
        return rib;
    }

    public String getPersonType() {
        return personType;
    }
}
