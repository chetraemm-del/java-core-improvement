package day04;

public class Main {
    public static void main(String[] args) {
//        PaymentProcessor processor = new ABAProcessor();
//        PaymentValidator validator = new PaymentValidator();
//
//        PaymentService service =
//                new PaymentService(processor, validator);
//
//        service.pay(100);

        PaymentProcessor processor = new ACLEDAProcessor();
        PaymentValidator validator = new PaymentValidator();

        PaymentService service =
                new PaymentService(processor, validator);

        service.pay(100);
    }
}
