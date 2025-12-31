package OPPs;

public class ATM {

     String accountHolderName;
    Double balance;

    ATM(String name, double bal) {
        this.accountHolderName=name;
        this.balance=bal;

    }
    public static void main(String[] args) {
        ATM atm=new ATM("raj",12546);
        atm.showBal();

    }
    void showBal()
    {
        System.out.println("tour current balance="+balance);
    }
}
