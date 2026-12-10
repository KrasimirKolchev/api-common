package com.krasimirkolchev.apicommon.event;

import com.krasimirkolchev.apicommon.enums.UserEventType;

import java.time.Instant;

public record UserEvent (
    String eventId,
    UserEventType userEventType,
    String userId,
    String keycloakId,
    String username,
    String email,
    String role,
    Instant createdAt) { }
