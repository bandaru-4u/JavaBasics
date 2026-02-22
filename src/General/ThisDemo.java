package General;

public class ThisDemo {

	String a="Global";
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
ThisDemo td=new ThisDemo();
td.getData("Local");
	}

	public void getData(String a)
	{
		System.out.println(a);
		System.out.println(this.a);
	}

}
