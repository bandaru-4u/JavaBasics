package General;

public class String_Builder {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		String s = "Welcome to Java Programming ";
		StringBuilder sb = new StringBuilder(s);
		sb.append("language");
		System.out.println("Appended Output is "+ sb);
		sb.reverse();
		System.out.println("Reverse Output is "+sb);
System.out.println(s.length());	
String s1="gfhghjkhk";

System.out.println(s1==s);

	for (int i=s.length()-1;i>0;i--) {
		System.out.print(s.charAt(i));
	}
	System.out.println("=======================");
	System.out.println(s.replaceAll("\\s", "").toLowerCase());
	
}
}