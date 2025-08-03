package vn.com.huylq.paymentservice.service.impl;

import org.springframework.stereotype.Service;
import vn.com.huylq.paymentservice.dto.request.PaymentRequest;
import vn.com.huylq.paymentservice.dto.response.PaymentResponse;
import vn.com.huylq.paymentservice.service.PaymentService;

@Service
public class PaymentServiceImpl implements PaymentService {

    @Override
    public PaymentResponse createPayment(PaymentRequest request) {
        return PaymentResponse.builder()
                .message("Payment created successfully")
                .build();
    }
}
