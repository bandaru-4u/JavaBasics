package JavaPractise;

import java.util.Scanner;

public class Exception_Handling {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Scanner s =new Scanner(System.in);
		System.out.print("Enter nuerator: ");
        int a = s.nextInt();
    	System.out.print("Enter denominator: ");
        int b = s.nextInt();
        try
        { 
        	int result =a/b;
        	System.out.println("Quotient is " +result);
        }
        catch(ArithmeticException e)
        {
        	System.out.println("Error occured");
        }
        
        finally
        {
        	s.close();
        }
	}
}
