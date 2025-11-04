package micro;

import java.util.EnumMap;
import java.util.Map;
import micro.model.PaymentMethod;
import micro.strategies.CreditCardPaymentStrategy;
import micro.strategies.PaypalPaymentStrategy;

public final class PaymentStrategyProvider {
  private final Map<PaymentMethod, IPaymentStrategy> registry = new EnumMap<>(PaymentMethod.class);

  public PaymentStrategyProvider register(IPaymentStrategy strategy) {
    registry.put(strategy.method(), strategy);
    return this;
  }

  public IPaymentStrategy get(PaymentMethod method) {
    return registry.get(method);
  }
}
