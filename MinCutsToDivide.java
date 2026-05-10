import java.util.*;
public class MinCutsToDivide
{
	public static void main(String x[])
	{
		Scanner val=new Scanner(System.in);
		System.out.println("Enter Num");
		int num=val.nextInt();
		
		if(num/2==0)
			System.out.println("0");
		else if(num%2==0)
			System.out.println(num/2);
		else
			System.out.println(num);
	}
}
