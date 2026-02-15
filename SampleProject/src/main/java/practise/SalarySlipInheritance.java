package practise;

import java.util.Scanner;

class class1{
	double bp,ded,bonus;
	
	public void getSalaryDetails(double bp,double ded,double bonus) {
		this.bp=bp;
		this.ded=ded;
		this.bonus=bonus;
	}
}

class class2 extends class1{
	double hra,pf;
	
	public void calculate() {
		hra=(bp*5/100);
		pf=(bp*20/100);
	}
}

class class3 extends class2{
	double total;
	
	public void calculateTotalSalary() {
		total=bp+hra-pf-ded+bonus;
	}
	
	public void displaySalarySlip() {
		System.out.println("\tSalary Slip");
		System.out.println("Basic Pay:"+bp);
		System.out.println("Deduction:"+ded);
		System.out.println("HRA:"+hra);
		System.out.println("PF:"+pf);
		System.out.println("Bonus:"+bonus);
		System.out.println("Total Salary by hand:"+total);
	}
}

public class SalarySlipInheritance {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		class3 c=new class3();
		Scanner sc=new Scanner(System.in);
		System.out.println("enter basic pay");
		double bp=sc.nextDouble();
		System.out.println("enter Deduction");
		double ded=sc.nextDouble();
		System.out.println("enter bonus");
		double bonus=sc.nextDouble();
		c.getSalaryDetails(bp, ded, bonus);
		c.calculate();
		c.calculateTotalSalary();
		c.displaySalarySlip();
	}

}
