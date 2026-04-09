public class BkashPayment extends Bankaccount implements OnlinePayment{
    BkashPayment(String accountholder,double blance) {
        super(accountholder, blance);
    }

    @Override
    public void pay(double amount) {
        if(blance>=amount){
            blance+= amount;
            blance-=amount;

            IO.println("bkash paid: " + amount);
        }
        else {
            IO.println("bkash payment faild.");
        }
    }

    @Override
    public void refund(double amount) {
        blance += amount;

        IO.println("bkash refunrd" + amount);
    }

    @Override
    void showBlance() {
        IO.println("bkash blance: "+blance);

    }
}
