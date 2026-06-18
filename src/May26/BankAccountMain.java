package May26;

public class BankAccountMain {
    public static void main(String[] args) {

        BankAccount b= new BankAccount(10000);
        b.deposit(7000);
        b.withdraw(1000);
        b.showBalance();


    }
}
