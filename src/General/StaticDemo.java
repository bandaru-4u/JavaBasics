package General;

public class StaticDemo {

	String name;
	String address;
static String city;
static int i;
static
{
	city = "New York";
	i=0;
}

	
	public StaticDemo(String name, String address)
	{
		this.name=name;
		this.address=address;
		i=i+1;
		System.out.println(i);
	}
	
	public void getData()
	{
		System.out.println(name+" "+address+" "+city);
	}

	
	public static void getCity()
	{
		System.out.println(city);
	}
	
	public static void main(String[] args) {

StaticDemo s1=new StaticDemo("A","1");
StaticDemo s2=new StaticDemo("B","11");
	s1.getData();
	s2.getData();

	}

}
