package day2;

public class Program_Calculate_Factorial_of_7 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int fact = 1;

        for (int i = 1; i <= 7; i++) {
            fact = fact * i;
        }

        System.out.println("1 * 2 * 3 * 4 * 5 * 6 * 7 = " + fact);
    }
}