package JavaPractise;


public class Check_If_A_String_Contains_Only_Digits {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

	String str = "Hello123";
	char[] c= str.toCharArray();
	boolean isNumeric = true;
	for(char c1: c)
	{
		if(!Character.isDigit(c1))
		{
			System.out.println("Not a digit");
			isNumeric=false;
			break;
		}
	}
	
	if(isNumeric)
	{System.out.println("Its a number");
	
	}
}
}