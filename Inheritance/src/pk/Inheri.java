package pk;
class P	
{
	void f1()
	{
		System.out.println("f1 method");
	}
}
class C extends P
{
	void f2()
	{
		System.out.println("f2 method");
	}
}
public class Inheri {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		P ob=new P();
		ob.f1();
		C obj=new C();
		obj.f1();
		obj.f2();
		
				

	}

}
