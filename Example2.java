/*Palindroome number*/
import java.util.*;
public class Example2
{
	public static void main(String x[])
	{
		Scanner val= new Scanner(System.in);
		System.out.println("Enter a number");
		int num=val.nextInt();
		
		int rev=0;
		int temp=num;
		while(num>0)
		{
			int digit=num%10;//121%10=1
			rev=rev*10+digit;
			num=num/10;
		}
		if(temp==rev)
		{
			System.out.println("NUmber is palindrome");
		}
		else
		{
			System.out.println("Number is not palindrome");
		}
	}
}
