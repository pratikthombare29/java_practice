//#2235 leetcode problem Add Two Integers
public class AddTwoInt{
	public int getSum(int a,int b){
		while(b!=0){
			int sumWithoutCarry=a^b;//sum ignoring carry
			int carry=(a&b)<<1;//carry
			
			a=sumWithoutCarry; //update a&b
			b=carry;
		}
		return a;//when carry is 0, a is the final sum
	}
	public static void main(String x[]){
		AddTwoInt sol=new AddTwoInt();
		System.out.println(sol.getSum(2,3));
	}
}

