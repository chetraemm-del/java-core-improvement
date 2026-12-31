package day02;

class Income extends Transaction {
    public Income(String description, double amount){
        super(description, amount);
    }
    @Override
    public void showType(){
        System.out.println("INCOME");
    }
}
