package Opps;//package Opps;
public class Bank {
    private int acc_no;
    private double balance;
    static String bank_name = "INDAN BANK";

    public Bank(int acc_no, double balance) {
        this.acc_no = acc_no;
        this.balance = balance;
    }


    public void deposit(double amt)
    {
        if(amt>0)
        {
            balance+=amt;
        }
    }
   public void withdraw(double amt)
    {
        if(amt>0 && amt<=balance)
        {
            balance-=amt;
        }
    }

    public double get_balance()
    {
        return balance;
    }


    public static void main(String[] args) {
        Bank user1=new Bank(39022973,4890.0);
        user1.deposit(10);
//        user1.withdraw(5.0);
        System.out.println(user1.get_balance());
    }
}


//class Bank {
//
//    private String accountNumber;
//    private double balance;
//    static String bankName = "Indian Bank";
//
//    Bank(String accountNumber, double balance) {
//        this.accountNumber = accountNumber;
//        this.balance = balance;
//    }
//
//    public void deposit(double amount) {
//        if (amount > 0) {
//            balance += amount;
//        }
//    }
//
//    public void withdraw(double amount) {
//        if (amount > 0 && amount <= balance) {
//            balance -= amount;
//        }
//    }
//
//    public double getBalance() {
//        return balance;
//    }
//}
//
//class main {
//    public static void main(String[] args) {
//        Bank acc1 = new Bank("A101", 1000);
//        acc1.deposit(500);
//        acc1.withdraw(200);
//        System.out.println(acc1.getBalance());
//        System.out.println(Bank.bankName);
//    }
//}