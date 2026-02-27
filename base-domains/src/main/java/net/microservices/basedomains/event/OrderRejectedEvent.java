package net.microservices.basedomains.event;

import lombok.Data;

@Data
public class OrderRejectedEvent {
    private Long orderId;
    private Long userId;
    private String reason;
}
