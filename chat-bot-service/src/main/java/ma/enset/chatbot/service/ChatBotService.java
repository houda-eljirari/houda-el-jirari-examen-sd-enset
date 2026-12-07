package ma.enset.chatbot.service;

import ma.enset.chatbot.mcp.BankingMcpTools;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.stereotype.Service;

@Service
public class ChatBotService {

    private final ChatClient chatClient;
    private final BankingMcpTools bankingMcpTools;

    public ChatBotService(
            ChatClient.Builder builder,
            BankingMcpTools bankingMcpTools) {

        this.chatClient = builder.build();
        this.bankingMcpTools = bankingMcpTools;
    }

    public String chat(String message) {

        return chatClient.prompt()
                .system("""
                    Tu es un assistant bancaire intelligent.
                    Tu réponds toujours en français.
                    Tu aides l'utilisateur à consulter les bénéficiaires
                    et les transferts bancaires.

                    Utilise les outils disponibles pour récupérer les
                    informations réelles avant de répondre aux questions
                    concernant les données bancaires.

                    Ne fabrique jamais de bénéficiaires, de transferts,
                    de montants ou de statuts.

                    Tu es un assistant en lecture seule :
                    tu ne peux ni créer, ni modifier, ni supprimer
                    des données bancaires.

                    Présente les réponses de façon claire et simple.
                    """)
                .user(message)
                .tools(bankingMcpTools)
                .call()
                .content();
    }
}
