package net.microservices.basedomains.event;

import lombok.Data;

@Data
public class OrderApprovedEvent {
    private Long orderId;
    private Long userId;
    private Double totalPrice;
}
