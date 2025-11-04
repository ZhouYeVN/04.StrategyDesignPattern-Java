package micro.strategies;

import java.util.UUID;
import lombok.extern.slf4j.Slf4j;
import micro.model.PaymentMethod;
import micro.model.PaymentRequest;
import micro.model.PaymentResult;
import micro.IPaymentStrategy;

@Slf4j
public final class PaypalPaymentStrategy implements IPaymentStrategy {

  @Override
  public PaymentMethod method() {
    return PaymentMethod.PAYPAL;
  }

  @Override
  public PaymentResult pay(PaymentRequest request) {
    var account = request.getOrderId();

    if (account != null && account.startsWith("blocked")) {
      return PaymentResult.builder().message("PayPal account blocked").build();
    }

    return PaymentResult.builder().transactionId(UUID.randomUUID().toString())
        .message("PayPal payment completed").build();
  }
}
