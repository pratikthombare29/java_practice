/*Given an integer n, return true if it is a power of two. Otherwise, return false.

An integer n is a power of two, if there exists an integer x such that n == 2x.

 

Example 1:

Input: n = 1
Output: true
Explanation: 20 = 1
Example 2:

Input: n = 16
Output: true
Explanation: 24 = 16
Example 3:

Input: n = 3
Output: false
*/
import java.util.*;

public class PowerTwoLee {
    public static void main(String[] args) {

        Scanner val = new Scanner(System.in);
        System.out.println("Enter number");
        int num = val.nextInt();

        boolean isPower = true;

        if (num <= 0) {
            isPower = false;
        } else {

            while (num > 1) {

                if (num % 2 != 0) {
                    isPower = false;
                    break;
                }

                num = num / 2;
            }
        }

        System.out.println(isPower);
    }
}
/*class Solution {
    public boolean isPowerOfTwo(int n) {
        
        if(n<=0){
            return false;
        }
        
            while(n>1){
                if(n%2!=0){
                    return false;
                }
                n=n/2;
            }
            return true;
        
    }
}
*/