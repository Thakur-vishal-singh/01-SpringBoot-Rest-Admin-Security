package tech.vishal.dto;

import lombok.Data;

@Data
public class PaymentCallbackRequest {
    private String razorpayPaymentId;
    private String razorpayOrderId;
    private String razorpaySignature;
}
