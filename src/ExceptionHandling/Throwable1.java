package ExceptionHandling;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;

public class Throwable1 {

	public static void main(String[] args) throws FileNotFoundException {
		// TODO Auto-generated method stub
abc();
System.out.println("After Exception Triggered");
	}

	
	public static void abc() throws FileNotFoundException
	{
		
			File f=new File("abc.txt");
FileInputStream fis = new FileInputStream(f);
	
			System.out.println("Exceptioon Triggered");
		}
	}
	
	
