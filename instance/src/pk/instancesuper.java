package pk;
class P
{
	int x=10;
}
class C extends P
{
	int x=20;
	void show()
	{
		int x=30;
		System.out.println(x);
		System.out.println(this.x);
		System.out.println(super.x);
	}
}
public class instancesuper {

	public static void main(String[] args) {
		C ob=new C();
		ob.show();
	}

}
