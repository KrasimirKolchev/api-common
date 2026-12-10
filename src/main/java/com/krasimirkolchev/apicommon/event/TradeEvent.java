package com.krasimirkolchev.apicommon.event;

import com.krasimirkolchev.apicommon.enums.TradeEventType;
import lombok.Data;

import java.math.BigDecimal;
import java.time.Instant;

@Data
public class TradeEvent {
    private String eventId;
    private String sagaId;
    private TradeEventType tradeEventType;
    private String keycloakId;
    private String fromCurrency;
    private String toCurrency;
    private BigDecimal quantity;
    private BigDecimal receivedQty;
    private Instant createdAt;
    private String reason;
}
