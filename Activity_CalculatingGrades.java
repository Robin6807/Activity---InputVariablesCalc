package javaPack;

import java.util.Scanner;

public class Activity_CalculatingGrades {

	public static void main(String[] args) {
		Scanner input = new Scanner(System.in);

		System.out.print("Enter name of the course: ");
		String coursename = input.nextLine();
		
		System.out.print("Enter number of minutes spent on the course in a week: ");
		int coursetime = input.nextInt();
		
		int hours = coursetime/60;
		int minutes = coursetime % 60;
		
		System.out.print("Enter first homework grade: ");
		int homework1 = input.nextInt();
		
		System.out.print("Enter second homework grade: ");
		int homework2 = input.nextInt();
		
		System.out.print("Enter third homework grade: ");
		int homework3 = input.nextInt();
		
		System.out.print("Enter fourth homework grade: ");
		int homework4 = input.nextInt();
		
		System.out.print("Enter first quiz grade: ");
		double quiz1 = input.nextDouble();
		
		System.out.print("Enter second homework grade: ");
		double quiz2 = input.nextDouble();
		
		System.out.print("Enter final exam grade: ");
		double finalexam = input.nextDouble();
		
		int toalhwgrade = (homework1 + homework2 + homework3 +homework4);
		double totalquizgrade = (quiz1 + quiz2);
		
		double averagehwgrade = (toalhwgrade/4);
		double averagequizgrade = (totalquizgrade/2);
		
		double weightedhw = ((averagehwgrade/100)*0.35);
		double weightedquiz = ((averagequizgrade/100)*0.15);
		double weightedexam = ((finalexam/100)*0.50);
		
		double overallgrade = ((weightedhw + weightedquiz + weightedexam)*100);
		int intoverallgrade = (int) overallgrade;
		
		System.out.println("Course name: " + coursename);
		System.out.println("Time spent on " + coursename + " in a week: " + hours + "hr" + minutes + "min");
		System.out.println("Average homework grade: " + averagehwgrade);
		System.out.println("Average quiz grade: " + averagequizgrade);
		System.out.println("Final exam grade: " + finalexam);
		System.out.println("Final overall grade: " + intoverallgrade);
		
	}

}
