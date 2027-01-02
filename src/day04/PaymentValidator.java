package day04;

public class PaymentValidator {
    public boolean isValidAmount(double amount){
        if(amount <= 0){
          return false ;
        }
        return true;
    }
}
