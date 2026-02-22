package JavaPractise;

//import java.util.Scanner;

public class RectMain {

	public static void main(String[] args) {
		
		try
		{
			Rect r = new Rect(5,3);
			System.out.println("Rectangle Area is "+r.calculatedArea());
		}
		catch(Exception e)
		{
System.out.println(e.getMessage());			
		}
		
		
		try
		{
			Rect r = new Rect(-5,-3);
			System.out.println("Rectangle Area is "+r.calculatedArea());
		}
		catch(Exception e)
		{
System.out.println(e.getMessage());			
		}
	}
}
