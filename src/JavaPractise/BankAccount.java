package JavaPractise;

public class BankAccount {

String accountNumber;
	double balance;
	
	
	public BankAccount(String accountNumber, double balance)
	{
		this.accountNumber = accountNumber;
		this.balance=balance;
	}
	
	public double getBalance()
	{
		return balance;
	}
	
	
	public void deposit(double amount)
	{
		if(amount<0)
		{
			System.out.println("Deposit Money should be positive");
		}
		else
		{
			balance = balance+amount;
			System.out.println("Updated Balance is "+balance);
		}
	}

public void withdraw(double amount)
{
	if(amount<0)
	{
		System.out.println("Withdraw Amount should be positive");
	}
	else if(amount>balance)
	{System.out.println("Insufficient Balance, Withdraw Denied");
}
	else
	{
		balance = balance-amount;
		System.out.println("Withdrawn money is "+amount+"& Updated Balance is "+balance);
	}
	
}


public void displayAccount()
{
	System.out.println("Account# is "+accountNumber);
	System.out.println("Balance is "+balance);
}
}