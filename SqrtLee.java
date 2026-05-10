/*sqrt
Example 1:

Input: x = 4
Output: 2
Explanation: The square root of 4 is 2, so we return 2.
Example 2:

Input: x = 8
Output: 2
Explanation: The square root of 8 is 2.82842..., and since we round it down to the nearest integer, 2 is returned.
*/
/*
import java.util.*;
public class SqrtLee
{
	public static void main(String x[])
	{
		Scanner val=new Scanner(System.in);
		System.out.println("Enter Number");
		int num=val.nextInt();
		
		int result=findSquareRoot(num);
		System.out.println("Squarre root"+result);
	}

public static int findSquareRoot(int  x)
{
	double sq=Math.sqrt(x);
	return (int)sq;
}
}
*/
/*
class Solution
{
	public int mySqrt(int x){
		if(x==0){
			return 0;
		}
			int left=1,
			right=x;
			
			int result=1;
			while(left<=right){
				int mid=left+(right-left)/2;
				
				long sqrt=(long) mid*mid;
				
				if(sqrt==x){
					return mid;
				}
				else if(sqrt<x){
					result=mid;
					left=mid+1;
				}
				else{
					right=mid-1;
				}
			}
			return result;
		}
}
*/
import java.util.*;
public class SqrtLee
{
	public static void main(String x[])
	{
		Scanner val=new Scanner(System.in);
		System.out.println("Enter num");
		int num=val.nextInt();
		
		int l=1;
		while(l*l<=num){
			l++;
		}
		System.out.println("Square root =" +(l-1));
	}
}

			
