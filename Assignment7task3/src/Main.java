/*Payment System – Abstraction + Interface
Create an interface OnlinePayment with pay(double amount) and refund(double amount). Create an abstract class BankAccount with fields String accountHolder, double balance, a method deposit(double amount), and an abstract method showBalance().
Create BkashPayment, NagadPayment, and RocketPayment classes extending BankAccount and implementing OnlinePayment. In Main, create objects of all three, then call deposit → pay → refund → showBalance().

 */
void main() {
    BkashPayment bkash = new BkashPayment("Shoptorshi",500);
    NagadPayment nagad = new NagadPayment("Shoptorshi",700);
    RocketPayment rocket = new RocketPayment("Shoptorshi",900);
    IO.println("Bkash  transation..");
    bkash.deposit(200);
    bkash.pay(300);
    bkash.refund(50);
    bkash.showBlance();

    IO.println("Nagad transation..");
    nagad.deposit(900);
    nagad.pay(400);
    nagad.refund(80);
    nagad.showBlance();

    IO.println("Rocket transtion..");
    rocket.deposit(600);
    rocket.pay(250);
    nagad.refund(30);
    nagad.showBlance();
}
