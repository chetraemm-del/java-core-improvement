package day04;

public class PaymentService {
    private final PaymentProcessor processor;
    private final PaymentValidator validator;
    public PaymentService(PaymentProcessor processor, PaymentValidator validator){
        this.validator = validator;
        this.processor = processor;
    }
    public void pay(double amount){
        if(!validator.isValidAmount(amount)){
            throw new IllegalArgumentException("Amount must be greater than 0!");
        }
        processor.processPayment(amount);
    }
}
