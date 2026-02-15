package practise;

public class ExceptionHandling {
	
	public static void checkArray (int index)throws ArrayIndexOutOfBoundsException {
		int[] arr= {1,2,3,4};
		if(arr[index]!=4) {
			//throw new ArrayIndexOutOfBoundsException();
			System.out.println("not found");
		}
		else {
			System.out.println("Number is present in the array");
		}
	}
	public static void main(String[] args) {
	
		try {
			checkArray(6);
			}
		catch(ArrayIndexOutOfBoundsException e) {
			System.out.println("not present");
		}
	}

}


/*public  static void checkAge(int age) throws ArithmeticException {
if(age<18) {
	throw new ArithmeticException();
}
else {
	System.out.println("Eligible");
}
}*/

/*	try {
checkAge(13);
}
catch(ArithmeticException e){
System.out.println("Not Eligible");
}
*/