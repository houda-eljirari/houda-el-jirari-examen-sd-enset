package ma.enset.beneficiary.event;

public class BeneficiaryCreatedEvent {

    private final String id;
    private final String name;
    private final String firstName;
    private final String rib;
    private final String personType;

    public BeneficiaryCreatedEvent(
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
