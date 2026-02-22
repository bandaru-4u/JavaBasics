package General;

public class SuperKeywordChild extends SuperKeywordParent {

	SuperKeywordChild()
	{
		super();
		System.out.println("Child class constructor");
	}	
	
	String name="child class variable";
	
	public void getData()
	{
				System.out.println("Child class method");
	
	}
	
	public void getMethods()
	{
				getData();
				super.getData();
				System.out.println(name);
				System.out.println(super.name);
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		SuperKeywordChild child= new SuperKeywordChild();
	
		child.getMethods();
				
		
	}
}
