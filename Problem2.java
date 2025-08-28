package practics;

import java.util.Scanner;

public class Problem2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		System.out.println("Swap concept without using third variable\r\n"
				+ "");
		
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter Your 1st Number:" );
		
		int num1 = sc.nextInt();
		
		System.out.println("Enter Your 2nd Number: ");
		
		int num2 = sc.nextInt();
		
		System.out.println("First Number is before swapping " + num1);
		System.out.println("Second Number is before swapping" + num2 + "\n");
		
		 num1 = num1 + num2;
		 num2 = num1 - num2;
		 num1 = num1 - num2;
		 
		 System.out.println("First Number is before swapping " + num1);
			System.out.println("Second Number is before swapping" + num2);

	}

}
