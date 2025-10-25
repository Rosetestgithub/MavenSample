package excelRead;

import java.io.IOException;

public class BookMain {

	public static void main(String[] args) throws IOException {
		// TODO Auto-generated method stub
		System.out.print(ExcelBook.getStringData(0, 0));
		System.out.print("\t"+ExcelBook.getStringData(0, 1));
		System.out.println();
		for(int i=1; i<4; i++) {
			System.out.print(ExcelBook.getStringData(i, 0));
			System.out.print("\t"+ExcelBook.getIntegerData(i, 1));
			System.out.println();
		}
		
		
	}

}
