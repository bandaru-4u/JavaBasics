package JavaPractise;
import java.util.Scanner;

public class PrimeNo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

	Scanner sc= new Scanner(System.in);
	int n=sc.nextInt();
	boolean isPrime=true;
	
	if(n<2)
	{isPrime=false;
	}
	else
	{
	for(int i=2;i<=Math.sqrt(n);i++)
	{
		if(n%i==0)
		{isPrime=false;
		break;
	}
	}
}
	if(isPrime)
	{
		System.out.println("It is prime");
	}
	else
	{
		System.out.println("It is not prime");
	}
	
	}
}
