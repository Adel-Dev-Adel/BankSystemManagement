public class Account {
   private String accountHolderName ;
   private long accountNumber ;
   private double accountBalance ;

    public Account(String accountHolderName, long accountNumber, double accountBalance) {
        this.accountHolderName = accountHolderName;
        this.accountNumber = accountNumber;
        this.accountBalance = accountBalance;
    }

    public String getAccountHolderName() {
        return accountHolderName;
    }

    public void setAccountHolderName(String accountHolderName) {
        this.accountHolderName = accountHolderName;
    }

    public long getAccountNumber() {
        return accountNumber;
    }

    public void setAccountNumber(long accountNumber) {
        this.accountNumber = accountNumber;
    }

    public double getAccountBalance() {
        return accountBalance;
    }

    public void setAccountBalance(double accountBalance) {
        this.accountBalance = accountBalance;
    }

    public void withdraw(double amount){
        if (amount>0){
        if(amount>getAccountBalance()){
            System.out.println("Amount is greater than your balance");
            System.out.println("Available Balance is : "+getAccountBalance());
            System.out.println();
        }else {
            double total = getAccountBalance()-amount;
            System.out.println("OK"+"\nthe new balance is : "+total);
            System.out.println("Withdraw done !\n");
            setAccountBalance(total);

        }

        }else {
            System.out.println("The amount can not be negative or 0\n ");
            amount=0;
        }
    }
    public void deposit(double amount){
        if (amount>0){
            double total =amount+getAccountBalance();
                System.out.println("New balance is : "+total);
            System.out.println("Deposit done !\n");
            setAccountBalance(total);
        }else {
            System.out.println("The amount can not be negative or 0 ");
            amount=0;
        }
    }

    @Override
    public String toString() {
        return "=================================="+"\n\n"+
                "Account Holder Name : "+getAccountHolderName()+"\n"+
                "Account Number : "+getAccountNumber()+"\n"+
                "Account Balance : "+getAccountBalance()+"\n\n"+
                "==================================";
    }
}
