package practise;

class Average{
	int n1,n2,n3,sum1;
	float num1,num2,num3,sum2;

	public Average(int n1,int n2,int n3) {
		this.n1=n1;
		this.n2=n2;
		this.n3=n3;
	}

	public Average(float num1,float num2,float num3) {
		this.num1=num1;
		this.num2=num2;
		this.num3=num3;
	}

	public int calculateIntAverage() {
		sum1=n1+n2+n3;
		return sum1;
	}

	public float calculateFloatAverage() {
		sum2=num1+num2+num3;
		return sum2;
	}
}

public class FindAverage {

	public static void main(String[] args) {
		Average a=new Average(10,20,30);
		int sum1=a.calculateIntAverage();
		System.out.println("Sum of three integer numbers ="+sum1);
		
		Average a1=new Average(10.1f,20.1f,30.1f);
		float sum2=a1.calculateFloatAverage();
		System.out.println("Sum of three float numbers ="+sum2);

	}

}
