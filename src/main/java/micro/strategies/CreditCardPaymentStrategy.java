package micro.strategies;

import java.util.UUID;
import lombok.extern.slf4j.Slf4j;
import micro.model.PaymentMethod;
import micro.model.PaymentRequest;
import micro.model.PaymentResult;
import micro.IPaymentStrategy;

@Slf4j
public final class CreditCardPaymentStrategy implements IPaymentStrategy {

  @Override
  public PaymentMethod method() {
    return PaymentMethod.CREDIT_CARD;
  }

  @Override
  public PaymentResult pay(PaymentRequest request) {
    var card = request.getOrderId();

    if (card != null && card.startsWith("blocked")) {
      return PaymentResult.builder().message("Card declined by issuer").build();
    }

    return PaymentResult.builder().transactionId(UUID.randomUUID().toString())
        .message("Card charged successfully").build();
  }
}
