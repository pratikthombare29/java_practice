
import java.util.*;
public class Example7
{
	public static void main(String x[])
	{
		Scanner val=new Scanner(System.in);
		int a[]=new int[5];
		
		System.out.println("Enter values in array");
		for(int i=0; i<a.length; i++)
		{
			a[i]=val.nextInt();
		}
		int maxValue=getMax(a);
		System.out.println("Max value is" +maxValue);
	}
	public static int getMax(int m[])
	{
		int max=m[0];
		for(int i=0; i<m.length; i++)
		{
			if(m[i]>max)
			{
				max=m[i];
			}
		}
		return max;
	}
}
