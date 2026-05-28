package com.docker.basics.src.model;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.*;

import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@JsonInclude(JsonInclude.Include.NON_NULL)
public class SessionResponse {
    private Long sessionId;
    private String sessionName;
    private String userName;
    private boolean favourite;
    private LocalDateTime createdAt;
}