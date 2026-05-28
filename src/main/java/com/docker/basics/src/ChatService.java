package com.docker.basics.src;

import com.docker.basics.src.model.*;

public interface ChatService {

    SessionResponse createSession(SessionRequest sessionRequest);

    String addMessage(Long sessionId, MessageRequest message);

    MessageHistoryResponse getMessagesHistory(Long sessionId);

    SessionResponse renameSessionName(Long sessionId, RenameSessionRequest renameSessionRequest);

    SessionResponse markSessionAsFavourite(Long sessionId, boolean favorite);

}
