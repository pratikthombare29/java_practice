/*Given an integer n, return true if it is a power of three. Otherwise, return false.

An integer n is a power of three, if there exists an integer x such that n == 3x.

 

Example 1:

Input: n = 27
Output: true
Explanation: 27 = 33
Example 2:

Input: n = 0
Output: false
Explanation: There is no x where 3x = 0.
Example 3:

Input: n = -1
Output: false
Explanation: There is no x where 3x = (-1).
 */
 import java.util.*;
 public class PowerThreeLee
 {
	 public static void main(String x[])
	 {
		 Scanner val=new Scanner(System.in);
		 System.out.println("Enter Number");
		 int num=val.nextInt();
		 
		 boolean isPower=true;
		 if(num<=0){
			 isPower=false;
		 }
		 else{
			 while(num>1){
				 if(num%3!=0){
					 isPower=false;
					 break;
				 }
			 
			 num=num/3;
			 }
		 }
		 System.out.println(isPower);
	 }
 }
 
		 
			 