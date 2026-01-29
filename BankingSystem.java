import java.util.*;
class BankAccount
{
	private String accNo;
	private String accHolder;
	private double balance;
	private ArrayList<String> transHistory;
	
	public BankAccount(String accNo,String accHolder,double initialBalance)
	{
		this.accNo=accNo;
		this.accHolder=accHolder;
		this.balance=initialBalance;
		this.transHistory=new ArrayList<>();
		addTransaction("Account Opened With Balance: $"+initialBalance);
	}
	
	private void addTransaction(String transaction)
	{
		String timestamp=new Date().toString();
		transHistory.add(timestamp+" - "+transaction);
	}
	
	public void deposit(double amount)
	{
		if(amount>0)
		{
			balance+=amount;
			addTransaction("Deposited:$"+amount);
			System.out.println("Deposited Successful");
		}
		else
		{
			System.out.println("Invalid Deposit Amount");
		}
	}
	
	public void withdraw(double amount)
	{
		if(amount>0)
		{
			if(amount<=balance)
			{
				balance-=amount;
				addTransaction("Withdrawn: $"+amount);
				System.out.println("Withdrawal Successful");
			}
			else
			{
				System.out.println("Insufficient Balance");
			}
		}
		else
		{
			System.out.println("Invalid Withdrawal Amount");
		}
	}
	
	public void showBalance()
	{
		System.out.println("Account Balance:$"+balance);
	}
	
	public void showTransactions()
	{
		System.out.println("Transaction History:");
		for(String transaction:transHistory)
		{
			System.out.println(transaction);
		}
	}
	
	public String getAccountNumber()
	{
		return accNo;
	}
	
	public String getAccountHolder()
	{
		return accHolder;
	}
}

class SavingsAccount extends BankAccount
{
	private double interestRate;
	
	public SavingsAccount(String accNo,String accHolder,double initialBalance,double interestRate)
	{
		super(accNo,accHolder,initialBalance);
		this.interestRate=interestRate;
	}
	
	public void addInterest()
	{
		double interest=getBalance()*interestRate/100;
		deposit(interest);
		System.out.println("Interest Added: $"+interest);
	}
	
	private double getBalance()
	{
		return 1000;
	}
}

public class BankingSystem
{
	private static ArrayList<BankAccount> accounts=new ArrayList<>();
	private static Scanner sc=new Scanner(System.in);
	
	private static void openNewAccount()
	{
		System.out.println("Open New Account");
		System.out.println("Enter Account Number:");
		String accNo=sc.nextLine();
		
		System.out.println("Enter Account Holder Name:");
		String name=sc.nextLine();
		
		System.out.println("Enter Initial Deposit: $");
		double deposit=sc.nextDouble();
		sc.nextLine();
		
		System.out.println("Account Type (1-Regular, 2-Savings):");
		String type=sc.nextLine();
		
		if(type.equals("2"))
		{
			accounts.add(new SavingsAccount(accNo,name,deposit,2.5));
			System.out.println("Savings Account Created With 2.5% Interest!");
		}
		else
		{
			accounts.add(new BankAccount(accNo,name,deposit));
			System.out.println("Regular Account Created!");
		}
	}
	
	private static void selectAccount()
	{
		System.out.println("Enter Account Number:");
		String accNo=sc.nextLine();
		
		BankAccount selectAccount=null;
		
		for(BankAccount account:accounts)
		{
			if(account.getAccountNumber().equals(accNo))
			{
				selectAccount=account;
				break;
			}
		}
		if(selectAccount==null)
		{
			System.out.println("Account Not Found");
			return;
		}
		System.out.println("Welcome, "+selectAccount.getAccountHolder());
		
		boolean inAccount=true;
		
		while(inAccount)
		{
			System.out.println("Account Menu:");
			System.out.println("1. Deposit Money");
			System.out.println("2. Withdraw Money");
			System.out.println("3. Check Balance");
			System.out.println("4. View Transactions");
			if(selectAccount instanceof SavingsAccount)
			{
				System.out.println("5. Add Interest (Savings)");
			}
			System.out.println("6. Back to Main Menu");
			System.out.println("Choose Option:");
			String ch=sc.nextLine();
			
			switch(ch)
			{
				case "1":
						System.out.println("Enter Deposit Amount: $");
						double depositAmount=sc.nextDouble();
						sc.nextLine();
						selectAccount.deposit(depositAmount);
						break;
				case "2":
						System.out.println("Enter Withdrawal Amount: $");
						double withdrawAmount=sc.nextDouble();
						sc.nextLine();
						selectAccount.withdraw(withdrawAmount);
						break;
				case "3":
						selectAccount.showBalance();
						break;
				case "4":
						selectAccount.showTransactions();
						break;
				case "5":
						if(selectAccount instanceof SavingsAccount)
						{
							((SavingsAccount) selectAccount).addInterest();
						}
						else
						{
							System.out.println("This Feature is For Savings Accounts Only");
						}
						break;
				case "6":
						inAccount=false;
						break;
				default:
						System.out.println("Invalid Choice");
			}
		}
	}
	
	public static void main(String args[])
	{
		System.out.println("Welcome to Simple Banking System");
		
		accounts.add(new BankAccount("ACC001","Sujal Mhetre",2000));
		accounts.add(new SavingsAccount("SAV001","Kunal Parit",4000,2.5));
		
		boolean running=true;
		
		while(running)
		{
			System.out.println("Main Menu:");
			System.out.println("1. Open New Account");
			System.out.println("2. Select Account");
			System.out.println("3. Exit");
			System.out.println("Choose Option (1-3):");
			
			String ch=sc.nextLine();
			
			switch(ch)
			{
				case "1":
						openNewAccount();
						break;
				case "2":
						selectAccount();
						break;
				case "3":
						running=false;
						System.out.println("Thank You For Banking With Us!");
						break;
				default:
						System.out.println("Invalid Choice Please Try Again!");
			}
		}
	}
}