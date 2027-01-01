package day03;

public class Main {
    public static void main(String[] args) {
        PaymentProcessor processor1 = new ABAProcessor();
        PaymentService service1 = new PaymentService(processor1);
        service1.pay(100);
        PaymentProcessor processor2 = new ACLEDAProcessor();
        PaymentService service2 = new PaymentService(processor2);
        service2.pay(200);
    }
}
