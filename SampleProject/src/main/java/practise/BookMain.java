package practise;

import java.io.IOException;

public class BookMain {

	public static void main(String[] args) throws IOException {
		// TODO Auto-generated method stub
		System.out.print(ExcelRead.getStringData(0, 0));
		System.out.print("\t"+ExcelRead.getStringData(0, 1));
		for(int i=1; i<4; i++) {
			System.out.println();
			System.out.print(ExcelRead.getStringData(i, 0));
			System.out.print("\t\t"+ExcelRead.getIntegerData(i, 1));
		
		}
		
	}

}
