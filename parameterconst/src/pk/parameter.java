package pk;
class P
{
	P()
	{
		this(10);
		System.out.println("P zero constructor");
	}
	P(int x)
	{
		System.out.println("P parameter constructor"+x);
	}
}
class C extends P
{
	C()
	{
		System.out.println("C zero constructor");
	}
	C(int x,int y)
	{
		this();
		System.out.println("C parameter constructor"+" "+" "+y);
	}
}
public class parameter {

	public static void main(String[] args) {
		C ob=new C(10,20);
	}

}
