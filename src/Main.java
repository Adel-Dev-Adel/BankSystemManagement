import java.util.InputMismatchException;
import java.util.Scanner;


public class Main {
    public static void menu(){
        System.out.println("1. Add an Account");
        System.out.println("2. Remove an Account");
        System.out.println("3. Search for an Account");
        System.out.println("4. Deposit to an Account");
        System.out.println("5. Withdraw from an Account");
        System.out.println("6. Display all Accounts");
        System.out.println("99. exit\n");
    }


    public static void main(String[] args){
        Scanner in = new Scanner(System.in);
        BankSystem bankSystem = new BankSystem();
        int choose = 0;
        long  accountNumber =0;
        double amount ;
        double accountBalance ;
        String accountHolderName ;
        String accountNumberinput ;
        boolean running = true ;
        while (running){
            menu();
            try{
                choose = in.nextInt();
                in.nextLine();
                switch (choose){
                    case 1:
                        System.out.println("Enter Account holder name : ");
                        accountHolderName = in.nextLine();
                        System.out.println("Enter Account balance : ");
                        accountBalance = in.nextDouble();
                        System.out.println("Enter Account Number : ");
                        accountNumberinput = in.next();
                        if(accountNumberinput.length()==10&&accountNumberinput.matches("\\d{10}")){
                            accountNumber = Long.parseLong(accountNumberinput);

                        }else {
                            System.out.println("only 10 numbers");
                            break;
                        }

                        if(accountBalance>0&&accountNumber>0){
                        bankSystem.addAccount(new Account(accountHolderName,accountNumber,accountBalance));
                        }else {
                            System.out.println("Balance or Account number must not be negative\n");
                        }

                        break;
                    case 2:
                        System.out.println("Enter an Account Number to close ");
                        accountNumber = in.nextLong();
                        bankSystem.closeAccount(accountNumber);
                        break;

                    case 3:
                        System.out.println("Enter an Account Number to Search ");
                        accountNumber = in.nextLong();
                        bankSystem.searchAccount(accountNumber);
                        break;
                    case 4:
                        System.out.println("Enter an Account Number to deposit ");
                        accountNumber = in.nextLong();
                        System.out.println("Enter how much you want ");
                        amount = in.nextDouble();
                        bankSystem.depositToNumber(accountNumber,amount);
                        break;

                    case 5:
                        System.out.println("Enter an Account Number to Withdraw ");
                        accountNumber = in.nextLong();
                        System.out.println("Enter how much you want ");
                        amount = in.nextDouble();
                        bankSystem.withdrawFromNumber(accountNumber,amount);
                        break;

                    case 6:
                        bankSystem.displayAccount();
                        break;
                    case 99:
                        System.out.println("thank you");
                        running = false ;
                        break;
                    default:
                        System.out.println("Enter a valid choose from menu\n");
                        break;
                }
            }catch (InputMismatchException e ){
                System.out.println("Error : Enter a valid number\n");
                in.nextLine();
            }
        }



    }
}