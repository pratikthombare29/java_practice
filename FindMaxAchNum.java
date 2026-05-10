/*Example 1:

Input: num = 4, t = 1

Output: 6

Explanation:

Apply the following operation once to make the maximum achievable number equal to num:

Decrease the maximum achievable number by 1, and increase num by 1.
Example 2:

Input: num = 3, t = 2

Output: 7

Explanation:

Apply the following operation twice to make the maximum achievable number equal to num:

Decrease the maximum achievable numb
*/
import java.util.*;
public class FindMaxAchNum
{
	public static void main(String x[])
	{
		Scanner val=new Scanner(System.in);
		System.out.println("Enter Number");
		int num=val.nextInt();
		
		System.out.println("Enter t value");
		int t=val.nextInt();
		
			int result=num+(2*t);
		
		System.out.println(result);
		
	}
}
