public class checkoutservice{

    public double amt;
    private PaymentStrategy s;

    public checkoutservice(double amt){
            this.amt=amt;
    }

    public void setStrategy(PaymentStrategy s){
            this.s=s;
    }

    //change
    public boolean pay(){
        if(s==null){
            System.out.println("first select the payment method!!");
            return false;
        }
        return s.pay(amt);
    }

}
