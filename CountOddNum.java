import java.util.*;
public class CountOddNum{
	public static void main(String x[])
	{
		Scanner val=new Scanner(System.in);
		System.out.println("Enter a Low Num :");
		int low=val.nextInt();
		System.out.println("Enter a High Num");
		int high=val.nextInt();
	
		int count=0; 
		for(int i=low; i<high; i++)
		{
			if(i%2!=0){
				count++;
			}
		}
		System.out.println("Total odd Num :"+ count);
	}
}

/*class Solution {
    public int countOdds(int low, int high) {
        // Optimized formula
        return (high + 1) / 2 - (low / 2);
    }
}