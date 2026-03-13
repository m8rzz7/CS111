import java.util.ArrayList;

public class BankAccountTester{
    public static void main(String[] args){
        BankAccount fransAccount= new BankAccount();
        fransAccount.deposit(1000);
        BankAccount joesAccount = new BankAccount(2000);
        System.out.println(fransAccount);
        System.out.println(joesAccount);
        fransAccount.transferToMe(joesAccount, 500);
        System.out.println(fransAccount);
        double bal = joesAccount.getBalance();
        joesAccount.withdraw(bal);
        System.out.println(joesAccount.getBalance());

        ArrayList <BankAccount> bank = new ArrayList <BankAccount>();
        bank.add(fransAccount);
        bank.add(joesAccount);
        bank.add(new BankAccount(100));
        bank.add(new BankAccount());
        //System.out.println(bank);
        /*for (BankAccount elt : bank){
            System.out.println(elt);
        }*/
        for (int i = 0; i < bank.size(); i ++){
            BankAccount b = bank.get(i);
            System.out.println("Account Number: "+ b.getAcctNumber());
            System.out.println("Balance: " +b.getBalance());
            System.out.println();
        }
    }
}