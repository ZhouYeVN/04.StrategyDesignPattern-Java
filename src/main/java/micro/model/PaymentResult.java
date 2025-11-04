package micro.model;

import lombok.Builder;
import lombok.ToString;
import lombok.Value;

@Value
@Builder
@ToString
public class PaymentResult {
  String transactionId; // may be null on failure/decline
  String message;
}
