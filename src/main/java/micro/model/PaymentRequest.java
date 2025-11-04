package micro.model;

import java.math.BigDecimal;
import lombok.Builder;
import lombok.Value;

@Value
@Builder
public class PaymentRequest {
  String orderId;
  BigDecimal amount;
}
