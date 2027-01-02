package day04;

public class ABAProcessor implements PaymentProcessor {
    @Override
    public void processPayment(double amount) {
        System.out.println("Processing payment with ABA: " +  amount);
    }
}
