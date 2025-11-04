package micro;

import lombok.RequiredArgsConstructor;
import micro.model.PaymentRequest;
import micro.model.PaymentResult;

@RequiredArgsConstructor
public final class CheckoutService {
  private final IPaymentStrategy strategy;

  public PaymentResult pay(PaymentRequest request) {
    return strategy.pay(request);
  }
}

