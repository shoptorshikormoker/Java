public class RocketPayment extends Bankaccount implements OnlinePayment{
    RocketPayment(String accountholder,double blance){
        super(accountholder, blance);
    }

    @Override
    public void pay(double amount) {
        if(blance>= amount){
            blance+= amount;
            blance-=amount;
            IO.println("Rocket paid: "+amount);
        }
        else {
            IO.println("Payment failed.");
        }
    }

    @Override
    public void refund(double amount) {
        blance+= amount;
        IO.println("Rocket refuned: "+amount);
    }

    @Override
    void showBlance() {
        IO.println("Rocket blance: "+ blance);
    }
}
