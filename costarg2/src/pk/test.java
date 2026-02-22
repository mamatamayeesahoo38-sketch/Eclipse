package pk;
class P
{
	static int x;
	P()
	{
		System.out.println("P zC");
	}
	int y;
	static
	{
		System.out.println("static block P");
	}
	{
		System.out.println("nonstatic block P");
	}
}
class C extends P
{
	C()
	{
		System.out.println("c zC");
	}
	static int a;
	int b;
	static
	{
		System.out.println("staatic block c");
	}
	{
		System.out.println("nonstatic block c");
	}
}
public class test {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		C ob=new C();

	}

}
