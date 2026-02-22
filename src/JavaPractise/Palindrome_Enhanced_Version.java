package JavaPractise;

public class Palindrome_Enhanced_Version {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		String str="madam";
		String reverse= new StringBuffer(str).reverse().toString();
		System.out.println((str.equalsIgnoreCase(reverse))? "Pallindrome" : "Not a pallindorme");
	}
}