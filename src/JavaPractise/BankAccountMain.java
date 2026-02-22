package JavaPractise;
import java.util.Scanner;

public class BankAccountMain {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

	BankAccount account = new BankAccount("123456789", 500.0);
	
	account.displayAccount();
     account.deposit(200);
     account.withdraw(100);
     account.withdraw(700); // Should fail
     account.withdraw(-50); // Should fail
     account.deposit(-20);  // Should fail
     account.withdraw(600); // Withdraw full balance
     account.displayAccount();
	
	}
}
