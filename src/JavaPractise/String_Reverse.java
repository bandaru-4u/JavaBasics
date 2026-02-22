package JavaPractise;
public class String_Reverse {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		String str= "hello";
	
		char[] ch =str.toCharArray();
		
		System.out.println(ch[4]);
		
		for(int i=ch.length-1; i>=0;i--)
		{
			System.out.print(ch[i]);
		}
		
	}

}
