package ma.enset.chatbot.client;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;

import java.util.List;
import java.util.Map;

@Component
public class TransferClient {

    private final RestClient restClient;

    public TransferClient(
            RestClient.Builder builder,
            @Value("${banking.transfer-service.url}") String url) {

        this.restClient = builder.baseUrl(url).build();
    }

    public List<Map<String, Object>> getAllTransfers() {
        return restClient.get()
                .uri("/api/transfers")
                .retrieve()
                .body(new ParameterizedTypeReference<>() {});
    }

    public Map<String, Object> getTransferById(String id) {
        return restClient.get()
                .uri("/api/transfers/{id}", id)
                .retrieve()
                .body(new ParameterizedTypeReference<>() {});
    }
}
