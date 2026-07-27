import java.util.ArrayList;

public class BankSystem {
    private ArrayList <Account>accounts =new ArrayList<>();

    private Account getByNumber(long accountNumber){


        for (int index = 0 ; index<accounts.size();index++){
            if(accounts.get(index).getAccountNumber() == accountNumber){
                return accounts.get(index);
            }
        }
        return null;
    }

    public void addAccount(Account account){
        Account account1 =getByNumber(account.getAccountNumber());
        if(account1 == null){
            accounts.add(account);
            System.out.println("Added successfully");

        }else{
            System.out.println("this number is already exist");
        }

    }
    public void closeAccount(long accountNumber){
        Account account1 = getByNumber(accountNumber);
        if(account1 ==null ){
            System.out.println("No account with this number");
        }else{
            accounts.remove(account1);
            System.out.println("Account no : "+accountNumber+" Closed");

        }
    }
    public void searchAccount(long accountNumber){
        Account account1 = getByNumber(accountNumber);
        if(account1 == null){
            System.out.println("is not found\n");

        }else {
            System.out.println(account1);
        }
    }

    public void withdrawFromNumber(long accountNumber , double amount){
        Account account1 =getByNumber(accountNumber);
        if(account1==null){
            System.out.println("No account with this Number : "+accountNumber+"\n") ;
            System.out.println("\n");
        }else {
            account1.withdraw(amount);

        }
    }

    public void depositToNumber(long accountNumber , double amount){
        Account account1 =getByNumber(accountNumber);
        if(account1==null){
            System.out.println("No account with this Number : "+accountNumber+"\n") ;
        }else {
            account1.deposit(amount);

        }
    }



    public void displayAccount(){
        if(accounts.isEmpty()){
            System.out.println("no Account available");
        }else{
        for(Account account:accounts){
            System.out.println(account);
            System.out.println();
        }}
        System.out.println("Number of Accounts is : "+accounts.size()+"\n");
    }


}
