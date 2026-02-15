package practise;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;

import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ExcelRead {
	
	static FileInputStream f;
	static XSSFWorkbook w;
	static XSSFSheet s;
	
	public static String getStringData(int r, int c) throws IOException {
		f=new FileInputStream("C:\\Users\\HOME\\Desktop\\Book1.xlsx");
		w=new XSSFWorkbook(f);
		s=w.getSheet("Sheet1");
		XSSFRow row=s.getRow(r);
		XSSFCell cell=row.getCell(c);
		return cell.getStringCellValue();	
	}
	
	public static int getIntegerData(int r, int c) throws IOException {
		f=new FileInputStream("C:\\Users\\HOME\\Desktop\\Book1.xlsx");
		w=new XSSFWorkbook(f);
		s=w.getSheet("Sheet1");
		XSSFRow row=s.getRow(r);
		XSSFCell cell=row.getCell(c);
		return (int) cell.getNumericCellValue();
	}
}
