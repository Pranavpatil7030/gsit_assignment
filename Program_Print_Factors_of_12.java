package day2;

public class Program_Print_Factors_of_12 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
         int num=12;
         int count=1;
         while(count<=num)
         {
        	 if(num%count==0)
        		 System.out.println(count+ ",");
        	 count++;
         }
	}
}