public class upi implements PaymentStrategy {
    private String UpiId;

    public upi(String UpiId){
        this.UpiId=UpiId;
    }

    public boolean pay(double amt) {
        if(UpiId.contains("@")){
                 System.out.println(" payment of "+amt+" deducted from your upi!!")
                return true;
        }
        else{
            System.out.println(" payment is failed due to invalid upiId!!");
        }
        return false;
    }
}