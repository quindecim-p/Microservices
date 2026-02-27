package net.microservices.basedomains.event;

import lombok.Data;

@Data
public class OrderCreatedEvent {
    private Long orderId;
    private Long userId;
    private double totalPrice;
}
