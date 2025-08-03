package vn.com.huylq.customerservice.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import vn.com.huylq.customerservice.dto.request.PaymentRequest;
import vn.com.huylq.customerservice.dto.response.PaymentResponse;
import vn.com.huylq.customerservice.service.PaymentService;

@RestController
@RequestMapping("/private/v1/payments")
@RequiredArgsConstructor
public class PaymentController {

    private final PaymentService paymentService;

    @PostMapping
    public PaymentResponse createPayment(@RequestBody PaymentRequest request) {
        return paymentService.createPayment(request);
    }
}
