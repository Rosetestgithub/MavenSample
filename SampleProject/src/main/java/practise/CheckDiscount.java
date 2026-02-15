package practise;

import java.util.Scanner;

public class CheckDiscount {
	
	static double total;
	static double finalAmt;
	
	public static void calculateTotal(double p1,double p2) {
		total= p1+p2;
		System.out.println("Total= "+total);
	}
	
	public static void calculateDiscount() {
		if(total>5000) {
			System.out.println("Discount offer for purchasing greater than 5000");
			double discount=20*total/100;
			finalAmt=total-discount;
			System.out.println("Final Amount after calculating discount = "+finalAmt);
		}
		else {
			System.out.println("No Discount!!");
			finalAmt=total;
			System.out.println("Final Amount is "+finalAmt);
		}
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		//CheckDiscount cd=new CheckDiscount();
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the prices of item1");
		double item1=sc.nextDouble();
		System.out.println("Enter the prices of item2");
		double item2=sc.nextDouble();
		calculateTotal(item1, item2);
		calculateDiscount();
	}

}
