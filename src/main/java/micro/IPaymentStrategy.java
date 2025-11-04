package micro;

import micro.model.PaymentMethod;
import micro.model.PaymentRequest;
import micro.model.PaymentResult;

public interface IPaymentStrategy {
  PaymentMethod method();

  PaymentResult pay(PaymentRequest request);
}