package Bank;
import java.util.*;
public class Banker 
{
	public static void main(String[] arg) 
	{
		Scanner a= new Scanner(System.in);
		System.out.println("1.manager 2.customer 3.exit");
		System.out.println("enter your choice");
		int choice= a.nextInt();
		switch(choice)
		{
		case 1:
			manager(choice);
			break;
		case 2:
			System.out.println("1.create account 2.withdraw 3.deposite 4.history 5.change password 6.Transfer money 7.exit");
			int custchoice=a.nextInt();
			switch(custchoice) {
			case 1:
			{
				Caccount(custchoice);
			}
		    case 2:
		    {
		    	Withdraw(custchoice);
		    	
		    }
		    case 3:
		    {
		    	Deposite(custchoice);
		    	
		    }
		    case 4:
		    {
		    	History(custchoice);
		    	
		    }
		    case 5:
		    {
		    	Change_pass(custchoice);
		    	
		    }
		    case 6:
		    {
		    	Transfer_money(custchoice);
		    	
		    }
		    default:
		    {
		    	System.out.println("exit block works!!");
		    	break;
		    }
			}
			break;
		
       default:
    	   System.out.println("outer exit block work!!!");
    	   break;
		
			}
		}
	public static void manager(int n)
	{
		System.out.println("manager block works!!");
	}
	public static void Caccount(int s)
	{
		System.out.println("Caccount block works!!");
	}
	public static void Withdraw(int s)
	{
		System.out.println("Withdraw block works!!");
	}
	public static void Deposite(int s)
	{
		System.out.println("Deposite block works!!");
	}
	public static void History(int s)
	{
		System.out.println("History block works!!");
	}
	public static void Change_pass(int s)
	{
		System.out.println("Change_pass block works!!");
	}
	public static void Transfer_money(int s)
	{
		System.out.println("Transfer_money block works!!");
	}
}
