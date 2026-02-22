package JavaPractise;

import java.util.Scanner;

public class Print_Even_No_From_1to100 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();

		for(int i =1; i<=n;i++)
		{
			if(i%2==0)
			{
				continue;
			}
		System.out.println(i);	
		}
	}

}
