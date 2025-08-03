package vn.com.huylq.paymentservice.dto.request;

import lombok.*;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Builder
@ToString
public class PaymentRequest {

    private String orderId;
}
