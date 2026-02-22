package JavaPractise;

public class Calculate_the_sum_Of_digits_of_a_Number {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int n=1234;
		int sum = 0;
		System.out.println(n/10);
		System.out.println(n%10);
		
		while(n>0)
		{
		sum=sum+(n%10);
		n=n/10;
		}
		System.out.println("Sum of a given No "+sum);
	}
}