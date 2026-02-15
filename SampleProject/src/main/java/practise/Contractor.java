package practise;

public class Contractor extends Employee{
	double salary;
	
	public void calculateSalary(int hr) {
		salary=payment*hr;
		System.out.println("Salary of contractor by given working hr: "+salary);
	}

}
