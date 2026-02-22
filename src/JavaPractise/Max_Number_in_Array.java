package JavaPractise;


public class Max_Number_in_Array {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
int [] a= {3,19,2,55};
int max =0;

for(int i=0;i<=a.length-1;i++)
{
	if(a[i]>max)
	{
		max=a[i];
	}
}
	System.out.println("Max No is "+max);
	}
}
