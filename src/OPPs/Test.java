package OPPs;

public class Test {
    public static void main(String[] args) {
        ATM atm=new ATM("raj", 12000);
        atm.showBal();
        atm.balance=10.0;
        atm.showBal();
    }
}

