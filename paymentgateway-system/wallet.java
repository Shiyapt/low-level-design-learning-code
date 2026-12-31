public class wallet implements PaymentStrategy {
    private String walletId;
    private String phonenumber;
    private int wallatbalance=1000000;

    public wallet(String walletId,String phonenumber){
                this.walletId=walletId;
                this.phonenumber=phonenumber;
    }

    public boolean pay(double amt){
        if(amt>wallatbalance){
            System.out.println("Payment failed due insufficent balance!!!");
            return false;
        }
        if(amt>=0 && phonenumber.length()==10){
            wallatbalance-=amt;
            System.out.println("the wallet "+ phonenumber +" reduce amount by "+amt +" UPDATED BLANCE: "+ wallatbalance);
                return true;
        }else
            System.out.println("Payment failed due to invalid wallet address");
            return false;
    }
}