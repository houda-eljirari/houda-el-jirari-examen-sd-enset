package ma.enset.beneficiary.repository;

import ma.enset.beneficiary.entity.BeneficiaryEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BeneficiaryRepository
        extends JpaRepository<BeneficiaryEntity, String> {
}
