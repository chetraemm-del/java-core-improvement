package day02;

class Expense extends Transaction {
    public Expense(String description, double amount){
        super(description, amount);
    }
    @Override
    public void showType(){
        System.out.println("EXPENSE");
    }
}
