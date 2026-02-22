package JavaPractise;

//import java.util.Scanner;

public class String_Methods {

	public static void main(String[] args) {
		String a = "ABCD";
		String b = "ABCD";
		String c = "ABCDDDBC";

		System.out.println(a.compareTo(b));
		System.out.println(a.compareToIgnoreCase(b));

		System.out.println("Concatination is " + a.concat(b));

		System.out.println("Contains " + a.contains(b));

		System.out.println("Ends with " + a.endsWith("D"));
		System.out.println("Index of D " + a.indexOf("D"));

		System.out.println("Repeat " + a.repeat(2));

		System.out.println("Last Index Of " + c.lastIndexOf("D"));
		System.out.println("Last Index Of " + c.lastIndexOf("BC"));

		System.out.println("Substring from index 3 " + c.substring(3));
		System.out.println("Substring from index 3 to 5 " + c.substring(3, 6));

		boolean bool = false;
		System.out.println("Boolean Value is " + String.valueOf(bool));
		int kk = 2;
		System.out.println(String.valueOf(kk));

	}
}
