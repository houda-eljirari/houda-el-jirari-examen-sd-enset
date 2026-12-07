package ma.enset.chatbot.mcp;

import ma.enset.chatbot.client.BeneficiaryClient;
import ma.enset.chatbot.client.TransferClient;

import org.springframework.ai.tool.annotation.Tool;
import org.springframework.ai.tool.annotation.ToolParam;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Map;

@Component
public class BankingMcpTools {

    private final BeneficiaryClient beneficiaryClient;
    private final TransferClient transferClient;

    public BankingMcpTools(
            BeneficiaryClient beneficiaryClient,
            TransferClient transferClient) {

        this.beneficiaryClient = beneficiaryClient;
        this.transferClient = transferClient;
    }

    @Tool(description = "Consulter la liste de tous les bénéficiaires bancaires")
    public List<Map<String, Object>> getAllBeneficiaries() {
        return beneficiaryClient.getAllBeneficiaries();
    }

    @Tool(description = "Consulter les informations d'un bénéficiaire à partir de son identifiant")
    public Map<String, Object> getBeneficiaryById(
            @ToolParam(description = "Identifiant du bénéficiaire") String id) {

        return beneficiaryClient.getBeneficiaryById(id);
    }

    @Tool(description = "Consulter la liste de tous les transferts bancaires")
    public List<Map<String, Object>> getAllTransfers() {
        return transferClient.getAllTransfers();
    }

    @Tool(description = "Consulter les détails d'un transfert à partir de son identifiant")
    public Map<String, Object> getTransferById(
            @ToolParam(description = "Identifiant du transfert") String id) {

        return transferClient.getTransferById(id);
    }
}
