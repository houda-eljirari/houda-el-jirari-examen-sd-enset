package ma.enset.chatbot.controller;

import jakarta.validation.Valid;

import ma.enset.chatbot.dto.ChatRequest;
import ma.enset.chatbot.dto.ChatResponse;
import ma.enset.chatbot.service.ChatBotService;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/chat")
public class ChatBotController {

    private final ChatBotService chatBotService;

    public ChatBotController(ChatBotService chatBotService) {
        this.chatBotService = chatBotService;
    }

    @PostMapping
    public ResponseEntity<ChatResponse> chat(
            @Valid @RequestBody ChatRequest request) {

        String response = chatBotService.chat(request.message());

        return ResponseEntity.ok(new ChatResponse(response));
    }
}
