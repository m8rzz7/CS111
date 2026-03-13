public class BankAccount {

    // instance variables
    private double balance;
    private int accountNumber;
    public static int number =100; 
    /*private String fullName;
    private String address;*/

    // constructors
    public BankAccount(){
        this.balance = 0;
        accountNumber = number;
        number ++;
    }

    public BankAccount (double money){
        this.balance = money;
        accountNumber = number;
        number ++;
    }

    /*public BankAccount(String fullName, String address) {
        this.balance = 0;
        this.accountNumber = -1;
        this.fullName = fullName;
        this.address = address;
    }

    public BankAccount(double balance, int accountNumber, String fullName, String address) {
        this.balance = balance;
        this.accountNumber = accountNumber;
        this.fullName = fullName;
        this.address = address;
    }*/

    // getters
    public double getBalance()  { return this.balance; }
    public int getAcctNumber()  { return this.accountNumber; }
    //public String getFullName() { return this.fullName; }
    //public String getAddresss() { return this.address; }

    // miscellaneous functions
    public void deposit(double money) {
        this.balance += money;
    }

    public void withdraw(double money) {
        if(money <= this.balance) {
            this.balance -= money;
        }
    }

    //money <= b.balance
    public void transferToMe(BankAccount b, double money){
        b.withdraw(money);
        this.deposit(money);
    }

    public boolean equals(Object obj){
        if (! (obj instanceof BankAccount)){
            return false;
        }
        BankAccount other = (BankAccount)obj;
        return (this.accountNumber == other.accountNumber);
    }

    public String toString(){
        String s = "Account number: "+ this.accountNumber;
        s = s + ";  Balance = $" + this.balance;
        return s;
    }

    /*public static void main(String[] args) {
       BankAccount a1 = new BankAccount("Afsana Rahman", "123 Rutgers Rd"); 
       BankAccount a2 = new BankAccount(100, 12, "John Smith", "234 Rutgers Rd");
       a1.deposit(100);
       a2.withdraw(50);
       a1.getBalance();
    }*/
}