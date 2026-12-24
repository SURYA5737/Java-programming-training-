abstract class PAYMENT{
    double amount;
    PAYMENT(double amount){
        this.amount = amount;
    }
    abstract void payment();
}
class UPI_Payment extends PAYMENT{
    UPI_Payment(){
        super(1000.0);
    }
    @Override
    void payment(){
        System.out.println("Amount :" + amount);
        System.out.println("Payment type:" );
    }
}
class Creditcard extends PAYMENT{
    Creditcard(double amount){
        super(amount);
    }
    @Override
    void payment(){
        System.out.println("Credited amount:" + amount);
        System.out.println("Credit card payment successful");
    } 
}
class NetBanking extends PAYMENT{
    NetBanking(double amount){
        super(amount);
    }
    @Override
    void payment(){
        System.out.println("NetBanking amount:" + amount);
        System.out.println("NetBanking payment successful");
    }
}
