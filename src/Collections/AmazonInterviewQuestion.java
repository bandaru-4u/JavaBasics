package Collections;

import java.util.ArrayList;

public class AmazonInterviewQuestion {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int a[]= {4,5,5,5,4,6,6,9,4};
		
		ArrayList<Integer> al = new ArrayList<Integer>();
		
		for(int i =0;i<a.length;i++)
		{
			int k=1;
			if(!al.contains(a[i]))
			{
				for(int j=i+1;j<a.length;j++)
				{
					if(a[i]==a[j])
					{
						k++;		
					}
				}
				al.add(a[i]);				
				System.out.println(a[i] +" is repeated "+k+" times");
				
				if(k==1)
				{
					System.out.println("Unique No is "+ a[i]);
				}
			}
			
		}
	}
}