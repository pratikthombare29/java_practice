/*Example: WAP to create a function name as int getSum(int a[]) this function can accept an array as a parameter and calculate its sum and return it.
*/
import java.util.*;
public class Example6
{
	public static void main(String x[])
	{
		int a[]=new int[]{10,20,30,40,50};
		int result=getSum(a);
		System.out.println("Sum is"+result);
	}
	public static int getSum(int m[])
	{
		int s=0;
		for(int i=0; i<m.length; i++)
		{
			s=s+m[i];
		}
		return s;
	}
}
