package com.docker.basics.src;

import com.docker.basics.src.model.*;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@Slf4j
@RestController
@RequestMapping("/chat")
public class ChatController {
    private final ChatService chatService;

    public ChatController(ChatService chatService) {
        this.chatService = chatService;
    }

    @PostMapping("/session")
    public ResponseEntity<SessionResponse> createSession(@RequestBody SessionRequest sessionRequest) {
        log.info("Creating new session request for user: {}", sessionRequest.getUserName());
        SessionResponse response = chatService.createSession(sessionRequest);
        log.info("Session created successfully with ID: {}", response.getSessionId());
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }


    @PostMapping("/session/{sessionId}/message")
    public ResponseEntity<String> addMessage(@PathVariable Long sessionId,
                                             @RequestBody MessageRequest messageRequest) {
        log.info("Adding message to session ID: {}", sessionId);
        String result = chatService.addMessage(sessionId, messageRequest);
        log.info("Message added successfully to session ID: {}", sessionId);
        return ResponseEntity.status(HttpStatus.CREATED).body(result);
    }


    @GetMapping("/session/{sessionId}/messageHistory")
    public ResponseEntity<MessageHistoryResponse> getMessagesHistory(@PathVariable Long sessionId) {
        log.info("Fetching messages history for session ID: {}", sessionId);
        MessageHistoryResponse messageResponse = chatService.getMessagesHistory(sessionId);
        log.info("Retrieved messages count: {}, for session ID: {}", messageResponse.getMessages().size(), sessionId);
        return ResponseEntity.ok(messageResponse);
    }


    @PatchMapping("/session/{sessionId}/rename")
    public ResponseEntity<SessionResponse> renameSessionName(@PathVariable Long sessionId,
                                                             @RequestBody RenameSessionRequest renameSessionRequest) {
        log.info("Renaming session ID: {} to: {}", sessionId, renameSessionRequest.getSessionName());
        SessionResponse session = chatService.renameSessionName(sessionId, renameSessionRequest);
        log.info("Session ID: {} renamed successfully", sessionId);
        return ResponseEntity.ok(session);
    }

    @PatchMapping("/session/{sessionId}/favourite")
    public ResponseEntity<SessionResponse> markSessionAsFavourite(@PathVariable Long sessionId,
                                                                  @RequestParam boolean favorite) {
        log.info("Marking session ID: {} as favourite: {}", sessionId, favorite);
        SessionResponse session = chatService.markSessionAsFavourite(sessionId, favorite);
        log.info("Session ID: {} favourite status updated successfully", sessionId);
        return ResponseEntity.ok(session);
    }


}
