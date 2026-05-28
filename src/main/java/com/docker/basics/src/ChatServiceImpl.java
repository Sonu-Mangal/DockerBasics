package com.docker.basics.src;

import com.docker.basics.src.model.*;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Slf4j
@Service
public class ChatServiceImpl implements ChatService {
    private final ChatSessionRepository sessionRepository;
    private final MessageRepository messageRepository;

    public ChatServiceImpl(ChatSessionRepository sessionRepository, MessageRepository messageRepository) {
        this.sessionRepository = sessionRepository;
        this.messageRepository = messageRepository;
    }


    @Override
    public SessionResponse createSession(SessionRequest sessionRequest) {
        ChatSession session = ChatSession.builder()
                .userName(sessionRequest.getUserName())
                .sessionName(sessionRequest.getSessionName())
                .isFavourite(false)
                .build();
        ChatSession savedSession = sessionRepository.save(session);
        log.info("Created chat Session-ID: {} for user: {}", savedSession.getId(), savedSession.getUserName());
        return SessionMapper.toResponse(savedSession);
    }

    /**
     * Adds a new message to an existing chat session.
     * Validates that the session exists before adding the message.
     *
     * @param sessionId      The ID of the chat session
     * @param messageRequest The message request containing sender type, message content, and context
     * @return A success message with the saved message ID
     * @throws ResourceNotFoundException if the session does not exist
     */
    @Override
    public String addMessage(Long sessionId, MessageRequest messageRequest) {
        ChatSession chatSession = validateSessionId(sessionId);

        ChatMessage message = ChatMessage.builder()
                .session(chatSession)
                .senderType(messageRequest.getSenderType())
                .message(messageRequest.getMessage())
                .ragContext(messageRequest.getRagContext())
                .build();
        ChatMessage savedMessage = messageRepository.save(message);
        log.info("Added message with ID: {}, to Session-ID: {}", savedMessage.getId(), sessionId);
        return "Message added successfully with message ID: " + savedMessage.getId();
    }

    /**
     * Retrieves all messages for a specific chat session ordered by creation time.
     * Validates that the session exists before retrieving messages.
     *
     * @param sessionId The ID of the chat session
     * @return MessageHistoryResponse containing session info and messages
     * @throws ResourceNotFoundException if the session does not exist
     */
    @Override
    public MessageHistoryResponse getMessagesHistory(Long sessionId) {
        return null;
        /*ChatSession session = validateSessionId(sessionId);

        // Retrieve all messages for the session ordered by creation time
        var messages = messageRepository.findBySession_IdOrderByCreatedAtAsc(sessionId);
        log.info("Retrieved {} messages for Session-ID: {}", messages.size(), sessionId);

        // Build and return response with session info and messages
        return MessageHistoryResponse.builder()
                .sessionId(session.getId())
                .sessionName(session.getSessionName())
                .userName(session.getUserName())
                .favourite(session.isFavourite())
                .createdAt(session.getCreatedAt())
                *//*.messages(messages.stream()
                        .map(msg -> MessageResponse.builder()
                                .message(msg.getMessage())
                                .senderType(msg.getSenderType())
                                .ragContext(msg.getRagContext())
                                .createdAt(msg.getCreatedAt())
                                .build())
                        .toList())*//*
                .build();*/
    }

    /**
     * Renames an existing chat session.
     * Validates that the session exists before updating the name.
     *
     * @param sessionId            The ID of the chat session to rename
     * @param renameSessionRequest The request containing the new session name
     * @return The updated SessionResponse
     * @throws ResourceNotFoundException if the session does not exist
     */
    @Override
    public SessionResponse renameSessionName(Long sessionId, RenameSessionRequest renameSessionRequest) {
        ChatSession session = validateSessionId(sessionId);

        session.setSessionName(renameSessionRequest.getSessionName());
        ChatSession savedSession = sessionRepository.save(session);
        log.info("Renamed session ID: {} to: {}", savedSession.getId(), renameSessionRequest.getSessionName());
        return SessionMapper.toResponse(savedSession);
    }

    @Override
    public SessionResponse markSessionAsFavourite(Long sessionId, boolean favorite) {
        ChatSession session = validateSessionId(sessionId);
        session.setFavourite(favorite);
        ChatSession savedSession = sessionRepository.save(session);
        log.info("Session-ID: {} marked as favourite: {}", savedSession.getId(), savedSession.isFavourite());
        return SessionMapper.toResponse(savedSession);
    }

    /**
     * Validates that a session exists by ID.
     * Throws exception if session is not found.
     *
     * @param sessionId The ID of the session to validate
     * @return The ChatSession if found
     * @throws ResourceNotFoundException if the session does not exist
     */
    private ChatSession validateSessionId(Long sessionId) {
        ChatSession session = sessionRepository.findById(sessionId)
                .orElseThrow(() -> new ResourceNotFoundException("Invalid Session-ID: " + sessionId));
        return session;
    }


}
