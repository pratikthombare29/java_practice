/*Write a code in factorial number
*/
import java.util.*;
public class Example1
{
	public static void main(String x[])
	{
		Scanner val=new Scanner(System.in);
		System.out.println("Enter a number");
		int num=val.nextInt();
		
		int fact=1;
		while(num>0)
		{
			fact=fact*num;
			num--;
		}
		System.out.println("Factorial ="+ fact);
	}
}
