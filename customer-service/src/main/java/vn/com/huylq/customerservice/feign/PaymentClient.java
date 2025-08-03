package vn.com.huylq.customerservice.feign;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import vn.com.huylq.customerservice.dto.request.PaymentRequest;
import vn.com.huylq.customerservice.dto.response.PaymentResponse;

@FeignClient(name = "payment-service", url = "${feign.client.payment-service.url}")
public interface PaymentClient {

    @PostMapping("/private/v1/payments")
    PaymentResponse createPayment(@RequestBody PaymentRequest request);
}
