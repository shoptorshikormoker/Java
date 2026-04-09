public class NagadPayment extends Bankaccount implements OnlinePayment{
    NagadPayment(String accountholder,double blance){
        super(accountholder,blance);
    }

    @Override
    public void pay(double amount) {
        if(blance>= amount){
            blance+= amount;
            blance-= amount;
            IO.println("Nagad paid"+amount);
        }
        else {
            IO.println("Payment failed.");
        }
    }

    @Override
    public void refund(double amount) {
        blance+= amount;
        IO.println("Nagad refunded :" + amount);
    }

    @Override
    void showBlance() {
        IO.println("Nagad blance: " + blance);
    }
}
