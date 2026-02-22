package pk;
class P	
{
	P(int x)
	{
		System.out.println("PC");
	}
}
class C extends P
{
	C()
	{
		super(5);
	}
}
public class Test {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		C ob=new C();

	}

}
