package tech.vishal.dto;

import lombok.Data;

@Data
public class PaymentRequest {
    private Long productId;   // product being purchased
    private int amount;       // amount in INR
}
