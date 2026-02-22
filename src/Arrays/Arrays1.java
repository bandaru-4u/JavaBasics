package Arrays;

public class Arrays1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

int a[][]= {{2,4,5},{3,6,7},{1,8,9}};

int min=a[0][0];
int max=a[0][0];
for (int i=0;i<3;i++) {
	for(int j=0;j<3;j++) {
	min=(a[i][j]<min)?a[i][j]:min;
	max=(a[i][j]>max)?a[i][j]:max;	
	}

}
System.out.println("Min is "+min);
System.out.println("Max is "+max);
	}

}
