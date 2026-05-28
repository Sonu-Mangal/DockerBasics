package com.docker.basics.src;


import com.docker.basics.src.model.ChatSession;
import com.docker.basics.src.model.SessionResponse;

public class SessionMapper {

    public static SessionResponse toResponse(ChatSession chatSession) {
        if (chatSession == null) {
            return null;
        }

        return SessionResponse.builder()
                .sessionId(chatSession.getId())
                .sessionName(chatSession.getSessionName())
                .userName(chatSession.getUserName())
                .favourite(chatSession.isFavourite())
                .createdAt(chatSession.getCreatedAt())
                .build();
    }
}

