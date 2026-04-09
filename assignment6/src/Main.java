
void main() {
 SavingsAccount savingsAccount = new SavingsAccount(1000,500,10);
 DpsAccount dpsAccount = new DpsAccount(1500,1000,15);
 FixedDepositAccount fixedDepositAccount = new FixedDepositAccount(2000,1500,18);

 double savingsAccountInterest = savingsAccount.CalculateInterest(5);
    IO.println("Interest of savingsAccount is " + savingsAccountInterest);

    double dpsAccountInteest = dpsAccount.CalculateInterest(3);
    IO.println("Interest of dps account is " + dpsAccountInteest);

    double fixedDepositAccountInterest = fixedDepositAccount.CalculateInterest(7);
    IO.println("Interest of fixed account interest is " + fixedDepositAccountInterest);

}
