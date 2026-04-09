public class FixedDepositAccount extends BankAccount {

    public FixedDepositAccount(int accountNumber,double balance, double interestRate){
        this.accountNumber = accountNumber;
        this.balance = balance;
        this.interestRate = interestRate;
    }
}
