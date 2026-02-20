package projInheritance;
class P
{
	private int x;
	void show()
	{
		System.out.println("x value="+x);
	}
	P()
	{
		x=10;
	}
}
class C extends P
{
	private int y;
	void disp()
	{
		System.out.println("y value="+y);
	}
	C()
	{
		super();
		y=20;
	}
}

public class Singleinheritance {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		C ob=new C();
		ob.show();
		ob.disp();

	}

}
