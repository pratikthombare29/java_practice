
public class Example5
{
	public static void main(String x[])
	{
		int a[]=new int[]{10,20,30,40,50};
		show(a);
		
		System.out.println("Display Array");
		for(int i=0; i<a.length; i++)
		{
			System.out.println(a[i]);
		}
	}
	public static void show(int m[])
	{
		m[2]=100;
	}
}
