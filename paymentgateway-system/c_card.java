public class c_card implements PaymentStrategy {
     
    public String cardNumber,cvv,expdate;

    public c_card(String cardNumber, String cvv,String expdate){
            this.cardNumber=cardNumber;
            this.cvv=cvv;
            this.expdate=expdate;
    }

    public boolean pay(double amt){
            if(amt>=0 && cardNumber.length()==16){
                    System.out.println("payment of "+amt+" deducted from your card!!");
                    return true;
            }
            if(cardNumber.length()!=16)
            System.out.println("payment failed due to invalid card number");
            return false;
    }
}