package pk;
class P
{
	private void show()
	{
		System.out.println("hi show");
	}
	void look()
	{
		System.out.println("hi look");
		show();
	}
}
class C extends P
{
	void disp()
	{
		look();
		System.out.println("hi disp");
	}
}
public class look {

	public static void main(String[] args) {
		C ob=new C();
		ob.disp();
	}

}
