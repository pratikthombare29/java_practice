// WAP to convert days to years , month and week days 

import java.util.*;
public class Qestion1
{
	public static void main (String x[])
	{
		Scanner val = new Scanner(System.in);
		System.out.println("Enter a days:");          // user input 
		int totaldays =val.nextInt();
	                   // declare variable
		                                   // total days
		
		
		int years = totaldays / 365;             
		int remaindays = totaldays % 365 ;
		
		int month = remaindays / 30;
		remaindays = remaindays % 30;
		
		int week = remaindays / 7;
		int days = remaindays  % 7;
		
		System.out.println(totaldays + ":"+"years" + years + "month" + month + "week" + week + "days" + days);
	}
}
