package JavaPractise;

import java.util.Scanner;

public class FibonacciSeries {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner s =new Scanner(System.in);
		System.out.print("Enter Number of Terms ");
        int n=s.nextInt();
        
        int a=0;
        int  b=1;
        for(int i=1;i<=n;i++)
        {
System.out.print(a+" ");
int next =a+b;
a=b;
b=next;
        }
	
	
	
	}
}
