package ma.enset.beneficiary.handler;

import ma.enset.beneficiary.entity.BeneficiaryEntity;
import ma.enset.beneficiary.event.BeneficiaryCreatedEvent;
import ma.enset.beneficiary.repository.BeneficiaryRepository;
import org.axonframework.eventhandling.EventHandler;
import org.springframework.stereotype.Component;

@Component
public class BeneficiaryProjectionHandler {

    private final BeneficiaryRepository repository;

    public BeneficiaryProjectionHandler(
            BeneficiaryRepository repository) {
        this.repository = repository;
    }

    @EventHandler
    public void on(BeneficiaryCreatedEvent event) {

        BeneficiaryEntity beneficiary = new BeneficiaryEntity(
                event.getId(),
                event.getName(),
                event.getFirstName(),
                event.getRib(),
                event.getPersonType()
        );

        repository.save(beneficiary);
    }
}
