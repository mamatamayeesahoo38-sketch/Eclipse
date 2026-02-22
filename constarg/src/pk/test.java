package pk;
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
		System.out.println("C zC");
	}
	C(int x,int y)
	{
		System.out.println("C pC");
	}
}
public class test {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		C ob=new C();
		C obj=new C(10,20);

	}

}
