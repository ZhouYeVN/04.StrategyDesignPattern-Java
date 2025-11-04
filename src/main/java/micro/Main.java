package micro;

import java.math.BigDecimal;
import micro.model.PaymentMethod;
import micro.model.PaymentRequest;
import micro.model.PaymentResult;
import micro.strategies.CreditCardPaymentStrategy;
import micro.strategies.PaypalPaymentStrategy;

public class Main {
  public static void main(String[] args) {
    var provider = new PaymentStrategyProvider()
        .register(new CreditCardPaymentStrategy())
        .register(new PaypalPaymentStrategy());

    var requestCreditCard = PaymentRequest.builder().orderId("ORD-001").amount(new BigDecimal("29.90")).build();
    var checkout = new CheckoutService(provider.get(PaymentMethod.CREDIT_CARD));
    PaymentResult resultCreditCard = checkout.pay(requestCreditCard);
    System.out.println(resultCreditCard);

    var requestPaypal = PaymentRequest.builder().orderId("blocked-001").amount(new BigDecimal("29.90")).build();
    checkout = new CheckoutService(provider.get(PaymentMethod.PAYPAL));
    PaymentResult resultPaypal = checkout.pay(requestPaypal);
    System.out.println(resultPaypal);
  }
}
