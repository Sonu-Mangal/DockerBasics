package com.docker.basics.src.model;

import lombok.Data;

@Data
public class MessageRequest {

    private String senderType;

    private String message;

    private String ragContext;
}
