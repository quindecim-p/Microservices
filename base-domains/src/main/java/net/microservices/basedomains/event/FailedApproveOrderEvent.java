package net.microservices.basedomains.event;

import lombok.Data;

@Data
public class FailedApproveOrderEvent {
    private Long orderId;
    private Long userId;
    private Double totalPrice;
    private String reason;
}
