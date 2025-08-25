package tech.vishal.service;

import tech.vishal.dto.PaymentCallbackRequest;
import tech.vishal.dto.PaymentRequest;
import tech.vishal.dto.RazorpayOrderResponse;
import tech.vishal.entity.Payment;

public interface RazorpayService {

    RazorpayOrderResponse createOrder(PaymentRequest request) throws Exception;
    Payment verifyPayment(PaymentCallbackRequest callbackRequest) throws Exception;
}
