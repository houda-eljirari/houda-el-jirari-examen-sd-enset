package ma.enset.beneficiary.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "beneficiary_read_model")
public class BeneficiaryEntity {

    @Id
    private String id;

    private String name;
    private String firstName;
    private String rib;
    private String personType;

    public BeneficiaryEntity() {
    }

    public BeneficiaryEntity(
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
