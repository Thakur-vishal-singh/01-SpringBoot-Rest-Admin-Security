package tech.vishal.service;

import java.util.Base64;

import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;

import org.json.JSONObject;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import com.razorpay.Order;
import com.razorpay.RazorpayClient;

import tech.vishal.dto.PaymentCallbackRequest;
import tech.vishal.dto.PaymentRequest;
import tech.vishal.dto.RazorpayOrderResponse;
import tech.vishal.entity.Payment;
import tech.vishal.entity.Product;
import tech.vishal.repository.PaymentRepository;
import tech.vishal.repository.ProductRepository;

@Service
public class RazorpayServiceImpl implements RazorpayService {

    @Value("${razorpay.key_id}")
    private String keyId;

    @Value("${razorpay.key_secret}")
    private String keySecret;

    @Autowired
    private PaymentRepository paymentRepository;

    @Autowired
    private ProductRepository productRepository;

    @Override
    public RazorpayOrderResponse createOrder(PaymentRequest request) throws Exception {
        RazorpayClient client = new RazorpayClient(keyId, keySecret);

        JSONObject orderRequest = new JSONObject();
        orderRequest.put("amount", request.getAmount() * 100); // amount in paise
        orderRequest.put("currency", "INR");
        orderRequest.put("receipt", "txn_" + System.currentTimeMillis());
        orderRequest.put("payment_capture", 1);

        Order order = client.orders.create(orderRequest);

        // save payment in DB (status = created)
        Product product = productRepository.findById(request.getProductId())
                .orElseThrow(() -> new RuntimeException("Product not found"));

        Payment payment = new Payment();
        payment.setRazorpayOrderId(order.get("id"));
        payment.setAmount(order.get("amount"));
        payment.setCurrency(order.get("currency"));
        payment.setStatus(order.get("status"));
        payment.setProduct(product);

        paymentRepository.save(payment);

        return new RazorpayOrderResponse(
                order.get("id"),
                order.get("currency"),
                order.get("amount"),
                order.get("status")
        );
    }

    @Override
    public Payment verifyPayment(PaymentCallbackRequest callbackRequest) throws Exception {
        // fetch payment from DB
        Payment payment = paymentRepository.findByRazorpayOrderId(callbackRequest.getRazorpayOrderId());
        if (payment == null) {
            throw new RuntimeException("Payment not found");
        }

        // verify signature
        String payload = callbackRequest.getRazorpayOrderId() + "|" + callbackRequest.getRazorpayPaymentId();
        String expectedSignature = hmacSha256(payload, keySecret);

        if (expectedSignature.equals(callbackRequest.getRazorpaySignature())) {
            payment.setRazorpayPaymentId(callbackRequest.getRazorpayPaymentId());
            payment.setRazorpaySignature(callbackRequest.getRazorpaySignature());
            payment.setStatus("paid");
        } else {
            payment.setStatus("failed");
        }

        return paymentRepository.save(payment);
    }

    private String hmacSha256(String data, String secret) throws Exception {
        Mac sha256_HMAC = Mac.getInstance("HmacSHA256");
        SecretKeySpec secret_key = new SecretKeySpec(secret.getBytes(), "HmacSHA256");
        sha256_HMAC.init(secret_key);
        return Base64.getEncoder().encodeToString(sha256_HMAC.doFinal(data.getBytes()));
    }
}
