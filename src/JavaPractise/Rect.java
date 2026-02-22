package JavaPractise;

public class Rect {

	private double length;
	private double width;
	
public Rect(double length, double width) throws Exception
	{
	
	if(length<=0||width<=0)
	{
		throw new Exception("length and width should be positive");
	}
	
	this.length=length;
	this.width=width;
	}

public double calculatedArea()
{
		return length*width;	
}
	
}
