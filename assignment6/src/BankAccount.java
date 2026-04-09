public class BankAccount {
    int accountNumber;
    double balance;
    double interestRate;

    void deposit(){
   IO.println("Deposit..");
    }

    void withdraw(){
        IO.println("Withdraw..");
    }

    double CalculateInterest(int time){
        double interest = (this.balance * this.interestRate * time)/100;
        return interest;
    }

}
