package practise;

import java.util.Scanner;

public class FindArea {
	double area1, area2, area3;
	
	public void area(double r) {
		 area1=Math.PI*r*r;
		 System.out.println("Area of circle ="+area1);
	}
	
	public void area(double l,double b) {
		 area2=l*b;
		 System.out.println("Area of Rectangle ="+area2);
	}
	
	public void area(int s) {
		 area3=s*s;
		 System.out.println("Area of square ="+area3);
	}
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		FindArea a=new FindArea();
		Scanner sc=new Scanner(System.in);
		
		System.out.println("Enter radius");
		double r=sc.nextDouble();
		a.area(r);
		
		System.out.println("Enter length");
		double l=sc.nextDouble();
		System.out.println("Enter breadth");
		double b=sc.nextDouble();
		a.area(l, b);
		
		System.out.println("Enter side");
		int s=sc.nextInt();
		a.area(s);
	}

}
