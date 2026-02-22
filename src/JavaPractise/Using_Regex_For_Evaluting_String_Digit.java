package JavaPractise;

import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;

import java.util.Scanner;

public class Using_Regex_For_Evaluting_String_Digit {

	public static void main(String[] args) {

		
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter values");
		String str = sc.next();
		String str1 = sc.next();
		String str2 = sc.next();
	
System.out.println("Has only Charactes  "+str.matches("[A-Za-z]+"));
System.out.println("Has only Digits  "+str1.matches("\\d+"));
System.out.println("Has both characters and digits  "+str2.matches("(?=.*[A-Za-z])(?=.*\\d)[A-Za-z\\d]+"));
		sc.close();
	}
}
