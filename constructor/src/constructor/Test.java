package constructor;
class P
{
	P(int x)
	{
		System.out.println("P pC");
	}
	P()
	{
		System.out.println("P zC");
	}
}
class C extends P
{
	C()
	{
		System.out.println("c zC");
	}
	C(int x,int y)
	{
		System.out.println("c pC");
	}
}
public class Test {
	public static void main(String[] args) {
		//TODO Auto-generated method stub
		C ob=new C();
	}

}
