abstract class Bankaccount {
    String accountholder;
    double blance;

    Bankaccount(String accountholder,double blance){
        this.accountholder = accountholder;
        this.blance = blance;
    }
    void deposit(double amount){
        blance += amount;
        IO.println(accountholder + "deposit: " + blance);
    }
     abstract  void showBlance();
}

