package day04;

public class ACLEDAProcessor implements PaymentProcessor {
    @Override
    public void processPayment(double amount) {
        System.out.println("Processing payment with ACLEDA: " +  amount);
    }
}
