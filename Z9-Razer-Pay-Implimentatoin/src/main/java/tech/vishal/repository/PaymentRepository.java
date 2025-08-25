package tech.vishal.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import tech.vishal.entity.Payment;

public interface PaymentRepository extends JpaRepository<Payment, Long> {
    Payment findByRazorpayOrderId(String orderId);
}
