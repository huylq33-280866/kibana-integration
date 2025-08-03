package vn.com.huylq.customerservice.service;

import vn.com.huylq.customerservice.dto.request.PaymentRequest;
import vn.com.huylq.customerservice.dto.response.PaymentResponse;

public interface PaymentService {

    PaymentResponse createPayment(PaymentRequest request);
}
