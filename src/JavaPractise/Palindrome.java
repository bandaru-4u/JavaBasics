package JavaPractise;

import java.util.Scanner;

public class Palindrome {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner s =new Scanner(System.in);
		System.out.print("Enter String ");
        String str=s.nextLine();
        if(isPalindrome(str))
        {
            System.out.println("String is palindrome");        	
        }
        else {
        	System.out.println("String is not palindrome");        	
        }
        }
	
	
	public static boolean isPalindrome(String str)
	{
	       if(str.length()==0||str==null)
	       {
	    	   System.out.println("Cannot validate for Palindrome as its length is "+str.length());
	    	   return false;
	       }
	       if(str.length()==1)
	       {
	    	   System.out.println("Single character string is always a Palindrome");
	    	   return true;
	       }

		StringBuffer sb1= new StringBuffer(str);
		StringBuffer sb2= new StringBuffer(str);
		sb2=sb2.reverse();
		
			if(sb1.toString().equals(sb2.toString()))
			{
		return true;
			}
		return false;
	}
}
