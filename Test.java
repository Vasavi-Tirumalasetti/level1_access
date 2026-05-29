package nsm_nsv_programs;

public class Test {
	public int x;
	public void show()
	{
		System.out.println(x+2);
	}
	public static void main(String[] args)
	{
		Test t=new Test();
		t.x=10;
		t.show();
	}

}
