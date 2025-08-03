package vn.com.huylq.customerservice.dto.request;

import lombok.*;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Builder
@ToString
public class PaymentRequest {

    public String orderId;
}
