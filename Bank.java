import java.util.*;
//Creating a interface
interface Operations
{
    void deposit();
    void withdraw();
    void display();
}
//Creating User-defined Exception for insufficient Balance
class InsufficientBalanceException extends Exception
{
    InsufficientBalanceException(String message)
    {
        super(message);
    }
}
class Operation implements Operations
{
    Scanner s=new Scanner(System.in);
    int balance=0;
    //Function for Deposit
    public void deposit()
    {
        System.out.println("Enter the amount to deposit");
        int amount=s.nextInt();
        balance=balance+amount;
        System.out.println("Amount Deposited");
        System.out.println("Balance:"+balance);
    }
    //Function for Withdrawal
    public void withdraw()
    {
        System.out.println("Enter the amount to withdraw:");
        int amount=s.nextInt();
        try
        {
            if(amount>balance)
            {
                throw new InsufficientBalanceException("Insufficient balance");
            }
            balance=balance-amount;
            System.out.println("Amount Successfully Withdrawn");
            System.out.println("Balance:"+balance);
        }
        catch(InsufficientBalanceException e)
        {
            System.out.println(e.getMessage());
        }
    }
    //Function to Display the Balance
    public void display()
    {
        System.out.println("Balance:"+balance);
    }
}

public class Bank
{
    public static void main(String[] args)
    {
        Scanner s=new Scanner(System.in);
        Operations o=new Operation();
        int choice;
        //Switch-Case to handle bank operations
        do
        {
            System.out.println("1.Deposit ");
            System.out.println("2.Withdraw");
            System.out.println("3.Balance");
            System.out.println("4.Exit");
            System.out.println("Enter the choice");
            choice=s.nextInt();
            switch(choice)
            {
                case 1:
                    o.deposit();
                    break;
                case 2:
                    o.withdraw();
                    break;
                case 3:
                    o.display();
                    break;
                case 4:
                    break;
                default:
                    System.out.println("Invalid Choice");

            }
        }while(choice!=4);
        
        s.close();

    }
}