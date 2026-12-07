package ma.enset.chatbot.dto;

import jakarta.validation.constraints.NotBlank;

public record ChatRequest(
        @NotBlank(message = "La question ne peut pas être vide")
        String message
) {
}
