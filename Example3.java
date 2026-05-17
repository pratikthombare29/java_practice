/*Prime number*/
import java.util.*;
public class Example2
{
	public static void main(String x[])
	{
		Scanner val= new Scanner(System.in);
		System.out.println("Enter a number");
		int num=val.nextInt();
		
		int i=2;
		int flag=0;
		
		if(num<=1){
			flag=1;
		}
		else{
			while(i<=num/2)//2<2.5
			{
				if(num%i==0)
				{
					flag=1;
					break;
				}
			i++;
			}
		}
		if(flag==0)
		{
			System.out.println(num+"is a prime number");
		}
		else{
			System.out.println(num+" is not a prime number");
		}
	}
}

											