package day03;

public class PaymentService {
    private final PaymentProcessor processor;
    public PaymentService(PaymentProcessor processor){
        this.processor = processor;
    }
    public void pay(double amount){
        processor.processPayment(amount);
    }
}
