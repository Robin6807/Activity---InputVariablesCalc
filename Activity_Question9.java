package javaPack;

import java.util.Scanner;

public class Activity_Question9 {

	public static void main(String[] args) {
		Scanner input = new Scanner(System.in);

		System.out.print("Enter first grade: ");
		double num1 = input.nextDouble();

		System.out.print("Enter second grade: ");
		double num2 = input.nextDouble();
		
		System.out.print("Enter third grade: ");
		double num3 = input.nextDouble();

		System.out.print("Enter fourth grade: ");
		double num4 = input.nextDouble();
		
		System.out.print("Enter fifth grade: ");
		double num5 = input.nextDouble();
		
		System.out.println("Average = " + ((num1 + num2 + num3 + num4 + num5)/5));
		
	}

}
