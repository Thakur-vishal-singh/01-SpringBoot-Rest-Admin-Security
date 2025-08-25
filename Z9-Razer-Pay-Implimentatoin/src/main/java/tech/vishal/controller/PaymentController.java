package tech.vishal.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import tech.vishal.dto.PaymentCallbackRequest;
import tech.vishal.dto.PaymentRequest;
import tech.vishal.dto.RazorpayOrderResponse;
import tech.vishal.entity.Payment;
import tech.vishal.service.RazorpayService;

@RestController
@RequestMapping("/api/payment")
@CrossOrigin(origins = "*")
public class PaymentController {

    @Autowired
    private RazorpayService razorpayService;

    @PostMapping("/create-order")
    public RazorpayOrderResponse createOrder(@RequestBody PaymentRequest request) throws Exception {
        return razorpayService.createOrder(request);
    }

    @PostMapping("/verify")
    public Payment verifyPayment(@RequestBody PaymentCallbackRequest callbackRequest) throws Exception {
        return razorpayService.verifyPayment(callbackRequest);
    }
}
