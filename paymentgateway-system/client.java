public class client {
    public static void main(String [] args){
        double totalbill=1000;
        checkoutservice ser=new checkoutservice(totalbill);
        // ser.setStrategy(new c_card("1000333366669999","355","30/04/2006"));
        //  ser.setStrategy(new upi("shiyapt@paytm"));
        ser.setStrategy(new wallet("001","9631203474"));
        if(ser.pay()){
            System.out.println("order placed!!");
        }else{
            System.out.println("payment failed!!");
        }
    }
}
