package ma.enset.chatbot.client;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;

import java.util.List;
import java.util.Map;

@Component
public class BeneficiaryClient {

    private final RestClient restClient;

    public BeneficiaryClient(
            RestClient.Builder builder,
            @Value("${banking.beneficiary-service.url}") String url) {

        this.restClient = builder.baseUrl(url).build();
    }

    public List<Map<String, Object>> getAllBeneficiaries() {
        return restClient.get()
                .uri("/api/beneficiaries")
                .retrieve()
                .body(new ParameterizedTypeReference<>() {});
    }

    public Map<String, Object> getBeneficiaryById(String id) {
        return restClient.get()
                .uri("/api/beneficiaries/{id}", id)
                .retrieve()
                .body(new ParameterizedTypeReference<>() {});
    }
}
