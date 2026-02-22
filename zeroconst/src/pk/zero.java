package pk;
class P
{
	P()
	{
		System.out.println("P zero constructor");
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
		System.out.println("C parameter constructor"+" "+x+" "+y);
	}
}
public class zero {

	public static void main(String[] args) {
		C ob=new C(10,20);
	}

}
