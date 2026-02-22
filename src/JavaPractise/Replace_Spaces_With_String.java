package JavaPractise;

public class Replace_Spaces_With_String {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		String str = "Java is Awesome";
	System.out.println(str.replace(" ",""));

	//Another approach
	String[] s1=str.split(" ");
	for(String s: s1)
	{
		System.out.print(s);
	}
	}
}
