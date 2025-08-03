package vn.com.huylq.customerservice.service.impl;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import vn.com.huylq.customerservice.dto.request.PaymentRequest;
import vn.com.huylq.customerservice.dto.response.PaymentResponse;
import vn.com.huylq.customerservice.feign.PaymentClient;
import vn.com.huylq.customerservice.service.PaymentService;

@Service
@RequiredArgsConstructor
@Slf4j
public class PaymentServiceImpl implements PaymentService {

    private final PaymentClient paymentClient;

    @Override
    public PaymentResponse createPayment(PaymentRequest request) {
        try {
            return paymentClient.createPayment(request);
        } catch (Exception e) {
            log.error("Error creating payment: {}", e.getMessage(), e);
        }
        return PaymentResponse.builder()
                .message("Failed to create payment")
                .build();
    }
}
