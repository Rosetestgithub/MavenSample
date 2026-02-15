package practise;

import java.util.Scanner;

public class FullTimeEmployee extends Contractor{
	double salary;
	int constantHr=8;
	
	public void calculateSalary() {
		salary=payment*constantHr;
		System.out.println("Salary of full time employee : "+salary);
	}
	
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		FullTimeEmployee f=new FullTimeEmployee();
		Contractor c=new Contractor();
		
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter working hr of contractor");
		int hr=sc.nextInt();
		c.calculateSalary(hr);
		f.calculateSalary();
	}

}
