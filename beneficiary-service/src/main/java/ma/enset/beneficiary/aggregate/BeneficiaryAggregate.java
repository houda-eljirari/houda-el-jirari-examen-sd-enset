package ma.enset.beneficiary.aggregate;

import ma.enset.beneficiary.command.CreateBeneficiaryCommand;
import ma.enset.beneficiary.event.BeneficiaryCreatedEvent;
import org.axonframework.commandhandling.CommandHandler;
import org.axonframework.eventsourcing.EventSourcingHandler;
import org.axonframework.modelling.command.AggregateIdentifier;
import org.axonframework.modelling.command.AggregateLifecycle;
import org.axonframework.spring.stereotype.Aggregate;

import java.util.regex.Pattern;

@Aggregate
public class BeneficiaryAggregate {

    @AggregateIdentifier
    private String id;

    private String name;
    private String firstName;
    private String rib;
    private String personType;

    protected BeneficiaryAggregate() {
    }

    @CommandHandler
    public BeneficiaryAggregate(CreateBeneficiaryCommand command) {

        validateRib(command.getRib());

        AggregateLifecycle.apply(
                new BeneficiaryCreatedEvent(
                        command.getId(),
                        command.getName(),
                        command.getFirstName(),
                        command.getRib(),
                        command.getPersonType()
                )
        );
    }

    private void validateRib(String rib) {
        if (rib == null || !Pattern.matches("\\d{24}", rib)) {
            throw new IllegalArgumentException(
                    "Invalid RIB: it must contain exactly 24 digits."
            );
        }
    }

    @EventSourcingHandler
    public void on(BeneficiaryCreatedEvent event) {
        this.id = event.getId();
        this.name = event.getName();
        this.firstName = event.getFirstName();
        this.rib = event.getRib();
        this.personType = event.getPersonType();
    }
}
