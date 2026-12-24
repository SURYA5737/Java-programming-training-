class payment {
    void pay(String mode,double amount){
        System.out.println("Paying:"  +  amount  +  "via"  +  mode);
    }
}
class upipayment extends payment{
    @Override
    void pay(String mode,double amount){
        System.out.println("Zero free upi"  +  amount  +   mode);
    }
}
public class runtime2{
    public static void main(String[] args){
        //dynamic dispatch
        payment p = new upipayment();

        p.pay("Gpay",1200.50);
    }
}
