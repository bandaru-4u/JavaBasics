package ExceptionHandling;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;

public class Try_Catch {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
abc();
System.out.println("After Exception Triggered");
	}

	
	public static void abc()
	{
		try	
		{
			File f=new File("abc.txt");
FileInputStream fis = new FileInputStream(f);
		}
				
		catch(FileNotFoundException e)
		{
			System.out.println("Exception Message is "+e.getMessage());
		}
		finally
		{
			System.out.println("Finally Block");
		}
	}
	
	}
